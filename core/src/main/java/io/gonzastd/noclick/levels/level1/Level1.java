package io.gonzastd.noclick.levels.level1;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.PointMapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import io.gonzastd.noclick.noclick.assets.TextureRegions;
import io.gonzastd.noclick.levels.Level;
import io.gonzastd.noclick.levels.Player;
import io.gonzastd.noclick.noclick.labels.InteractText;
import io.gonzastd.noclick.noclick.labels.LabelTypes;
import io.gonzastd.noclick.noclick.labels.ObjectiveText;
import io.gonzastd.noclick.noclick.labels.TimerText;
import io.gonzastd.noclick.noclick.Constants;
import io.gonzastd.noclick.noclick.Utilities;
import io.gonzastd.noclick.objects.global.*;
import io.gonzastd.noclick.objects.attributes.Facing;
import io.gonzastd.noclick.objects.global.Timer;
import io.gonzastd.noclick.objects.global.devices.SDR;
import io.gonzastd.noclick.objects.global.radio.RadioChannel;
import io.gonzastd.noclick.objects.global.tiled.WaypointEntityBuilder;
import io.gonzastd.noclick.objects.global.tiled.WaypointEntityName;
import io.gonzastd.noclick.objects.global.tiled.WaypointsHandler;
import io.gonzastd.noclick.objects.types.collidable.GameMap;
import io.gonzastd.noclick.objects.ui.Symbol;

import java.util.*;

public class Level1 extends Level {
    private static final float FIRST_PHASE_TIME = 31;
    private static final float WAIT_TO_OPEN_CAR_TIME = 12;
    public static float CAR_PLATE_INTERACTION_RADIUS_DISTANCE = ((float) StaticCar.BOX_WIDTH / 2)
        + Constants.TILE_SIZE_IN_PIXELS * 2;
    public static float CAR_DOOR_INTERACTION_RADIUS_DISTANCE = ((float) StaticCar.BOX_HEIGHT / 2)
        + ((float) Player.BOX_HEIGHT / 2)
        + Constants.TILE_SIZE_IN_PIXELS;
    private static final float NPC_ALERT_RADIUS = 32f;
    public static float WAITING_TIME_FOR_RETURN_OF_NPCS = 3f;
    private final Utilities utilities = new Utilities();
    private Sound popSound;
    private Sound carLockSound;
    private Sound carUnlockSound;
    private final MapLayer parkingSlotsLayer;
    private final MapLayer waypointsLayer;
    private static final Color[] CAR_COLORS = {
        Color.RED,
        Color.BLUE,
        Color.GREEN,
        Color.YELLOW,
        Color.DARK_GRAY,
        Color.LIGHT_GRAY
    };
    private Map<Integer, StaticCar> cars;
    private final Map<StaticCar, Boolean> carLockStates = new HashMap<>();
    private InteractText seePlateMessage;
    private InteractText searchDocumentsMessage;

    private Map<String, Vector2> waypoints;
    private Timer firstPhaseTimer = new Timer(Level1.FIRST_PHASE_TIME);
    private TimerText firstPhaseTimerText;
    private boolean hasFirstPhaseFinished = false;
    private boolean hasFirstPhaseStarted = false;
    final Timer waitToOpenCarTimer = new Timer(Level1.WAIT_TO_OPEN_CAR_TIME);
    private TimerText waitToOpenCarTimerText;
    private final Array<Npc> npcs;
    private final Map<Npc, CarKey> npcCarKeys = new HashMap<>();
    private RadioChannel radioChannel;
    private StaticCar objectiveCar;

    public Level1() {
        super("map/level-one.tmx");
        TiledMap map = super.getMap();
        this.parkingSlotsLayer = map.getLayers().get("parkingSlots");
        this.waypointsLayer = map.getLayers().get("waypoints");
        this.npcs = new Array<>();
    }

    @Override
    protected void initializeLevel() {
        this.setBackgroundMusicPath("music/day_in_the_park.mp3");
        this.popSound = Gdx.audio.newSound(Gdx.files.internal("sounds/pop.ogg"));
        this.add(this.popSound);
        this.carLockSound = Gdx.audio.newSound(Gdx.files.internal("sounds/car_lock_sound.mp3"));
        this.add(this.carLockSound);
        this.carUnlockSound = Gdx.audio.newSound(Gdx.files.internal("sounds/car_unlock_sound.mp3"));
        this.add(this.carUnlockSound);
        int parkOffsetX = Constants.TILE_SIZE_IN_PIXELS * 8; // You can't go to the park that is 8 tiles long.
        GameMap drawableMap = new GameMap(super.getMapRenderer(),
            - ((float) parkOffsetX / 2),
            Player.BOX_HEIGHT - 1,
            Level.ORIGINAL_VIRTUAL_WIDTH,
            Level.ORIGINAL_VIRTUAL_HEIGHT,
            Level.ORIGINAL_VIRTUAL_WIDTH - Player.BOX_WIDTH - parkOffsetX,
            Level.ORIGINAL_VIRTUAL_HEIGHT - Player.BOX_HEIGHT * 2
        );
        super.add(drawableMap);


        HashMap<Integer, StaticCar> cars = new HashMap<>();
        MapObjects parkingSlots = this.parkingSlotsLayer.getObjects();
        Set<String> plates = new HashSet<>();
        for (MapObject parkingSlot : parkingSlots) {
            if (parkingSlot instanceof RectangleMapObject parkingSlotRectObj) { // A little check to avoid bad implementation on Tiled.
                Rectangle parkingSlotRect = parkingSlotRectObj.getRectangle();
                String facingStr = parkingSlot.getProperties().get("facing").toString();
                Facing facing = Facing.fromString(facingStr);
                String newPlate;
                Color newColor;

                do { newPlate = this.genPlate(); } // Solves Birth problem
                while (!plates.add(newPlate)); // Create new plate while adding plate to set fails (because this value already exists).
                newColor = this.genColor();
                int parkingSlotId = (int) parkingSlotRectObj.getProperties().get("id");
                String keycode = Integer.toHexString((newPlate + Math.random()).hashCode());
                StaticCar newCar = new StaticCar(
                    parkingSlotRect.x,
                    parkingSlotRect.y,
                    facing,
                    newColor,
                    newPlate,
                    parkingSlotId,
                    keycode
                );
                cars.put(parkingSlotId, newCar);
            }
        }
        this.cars = Map.copyOf(cars);
        for (StaticCar car : this.cars.values()) {
            this.carLockStates.put(car, car.isUnlocked());
        }
        Array<StaticCar> carsArray = new Array<>();
        carsArray.addAll(this.cars.values().toArray(new StaticCar[0]));
        super.addAll(carsArray);

        this.objectiveCar = carsArray.get(this.utilities.genRandomNumberInClosedInterval(0, carsArray.size - 1));

        HashMap<Level1Npcs, StaticCar> npcsCars = new HashMap<>();

        Level1Npcs objectiveNpc = Level1.getObjectiveNpc(this.objectiveCar);

        npcsCars.put(objectiveNpc, this.objectiveCar);

        for (Level1Npcs npc : Level1Npcs.values()) {
            if (npc == objectiveNpc) continue; // next iteration because it is already assigned
            int NpcParkingSlot = this.utilities.genRandomNumberInClosedInterval(npc.getFirstParkingSlot(), npc.getLastParkingSlot());
            npcsCars.put(npc, this.cars.get(NpcParkingSlot));
        }

        HashMap<String, Vector2> waypoints = new HashMap<>();
        MapObjects waypointObjects = this.waypointsLayer.getObjects();
        for (MapObject waypointObject : waypointObjects) {
            if (waypointObject instanceof PointMapObject waypoint) {
                waypoints.put(waypoint.getName(), waypoint.getPoint());
            }
        }

        this.waypoints = Map.copyOf(waypoints);

        this.radioChannel = new RadioChannel(
            this.player.getSyncedReadOnlyCenter(),
            StaticCar.SIGNAL_RANGE,
            StaticCar.SIGNAL_RANGE
        );
        for (StaticCar car : carsArray) {
            this.radioChannel.register(car);
        }
        for (Level1Npcs npc : Level1Npcs.values()) {
            StaticCar npcCar = npcsCars.get(npc);
            WaypointEntityBuilder npcWaypointEntity = new WaypointEntityBuilder(
                WaypointEntityName.NPC,
                npc.getNumber()
            );

            WaypointEntityBuilder npcCarWaypointEntity = new WaypointEntityBuilder(
                WaypointEntityName.STATIC_CAR,
                npcCar.getParkingSlotId()
            );

            Array<Vector2> npcPath = WaypointsHandler.concatenateEntitiesSteps(
                this.waypoints,
                npcWaypointEntity,
                npcCarWaypointEntity
            );

            Vector2 npcSpawn = WaypointsHandler.getSpawnPosition(
                npcWaypointEntity,
                this.waypoints
            );

            CarKey carKey = new CarKey(npcCar.getKeycode(), this.radioChannel);
            Npc npcEntity = new Npc(
                npc.getSpriteSheet(),
                npcSpawn,
                npcPath,
                Level1.WAITING_TIME_FOR_RETURN_OF_NPCS,
                carKey,
                null
            );
            this.npcs.add(npcEntity);
            this.npcCarKeys.put(npcEntity, carKey);
            this.radioChannel.registerTransmitter(carKey);
        }


        this.firstPhaseTimer.start();
        this.firstPhaseTimerText = new TimerText(this.firstPhaseTimer);
        this.addTextLabel(
            this.firstPhaseTimerText
        );
        this.firstPhaseTimer.start();

        this.player.addDevice(new SDR(this.radioChannel, this.player.getSyncedReadOnlyCenter()));
        this.hud.showModalBriefing(
            "Welcome to parking level",
            "Your job is to get the home address of the target. " +
                "\n\nFollow the objectives. When the timer ends, people will come. " +
                "Avoid getting close to them because they will be alerted. " +
                "\n\nThey'll come walking down the sidewalk so be careful where you will be positioned when they come." +
                "\n\nYou can walk with WASD keys. Pay attention to labels from the top left corner. " +
                "You will use (E) and (F) to interact. Be fast. Good luck!",
            () -> {
                this.addTextLabel(
                    new ObjectiveText(
                        1,
                        "Find the car with the next plate and stay near it: "
                            + this.objectiveCar.getPlate()
                    )
                );
            }
        );
    }

    private static Level1Npcs getObjectiveNpc(StaticCar objectiveCar) {
        Level1Npcs objectiveNpc = null;
        final Level1Npcs selectedObjectiveNpc;
        int objectiveParkingSlot = objectiveCar.getParkingSlotId();
        for (Level1Npcs npc : Level1Npcs.values()) {
            if (objectiveParkingSlot >= npc.getFirstParkingSlot()
                && objectiveParkingSlot <= npc.getLastParkingSlot()) {
                objectiveNpc = npc;
                break;
            }
        }
        if (objectiveNpc != null) {
            selectedObjectiveNpc = objectiveNpc;
        } else {
            throw new IllegalStateException("objective npc shouldn't be null");
        }
        return selectedObjectiveNpc;
    }

    private StaticCar findPlateInteractableCar() {
        for (StaticCar car : this.cars.values()) {
            if (Utilities.ObjectsCloseInAxis(
                this.player.getCenterCopy(),
                car.getCenterCopy(),
                Level1.CAR_PLATE_INTERACTION_RADIUS_DISTANCE,
                'x',
                car.getBounds())) {
                return car;
            }
        }
        return null;
    }

    private StaticCar findDoorInteractableCar() {
        Vector2 playerCenter = this.player.getCenterCopy();
        StaticCar nearestCar = null;
        float nearestDistance = Float.POSITIVE_INFINITY;

        for (StaticCar car : this.cars.values()) {
            Vector2 carCenter = car.getCenterCopy();
            float distance = Math.abs(playerCenter.y - carCenter.y);
            if (distance < nearestDistance && Utilities.ObjectsCloseInAxis(
                playerCenter,
                carCenter,
                Level1.CAR_DOOR_INTERACTION_RADIUS_DISTANCE,
                'y',
                car.getBounds())) {
                nearestCar = car;
                nearestDistance = distance;
            }
        }
        return nearestCar;
    }

    @Override
    protected void updateLevel(float delta) {
        this.updateCarLockEvents();
        this.firstPhaseTimer.updateTimeLeft(delta);
        this.hud.updateLabelsTable(LabelTypes.TIMER.getType());

        if (this.firstPhaseTimer.isTimeFinished() && !this.hasFirstPhaseStarted) {
            this.hud.showModalBriefing(
                "ATTENTION",
                "People will come. The time has ended and you should have already found the objective car." +
                    "\n\nIts the time to use your tool to enter the car and get the confidential documents (F)! " +
                    "\n\nPress button (2) on your keyboard to select SDR tool and then do one of the next attacks:" +
                    "\n* Copy car key signal (C), then repeat the same signal to open (R)" +
                    "\n* Once the person unlocked the car, do Jamming (J) to interfere/block the lock signal, to prevent the car from locking again.",
                () -> {
                    this.addTextLabel(
                        new ObjectiveText(
                            2,
                            "Do one of the next attacks: Copy & repeat or Jamming "
                        )
                    );
                    this.addAll(this.npcs);
                    this.hasFirstPhaseStarted = true;
                }
            );
            return;
        }
        if (this.hasFirstPhaseStarted && !this.hasFirstPhaseFinished) {
            for (int i = this.npcs.size - 1; i >= 0; i--) {
                Npc npc = this.npcs.get(i);
                npc.handleMovement(delta);
                if (npc.isFinished()) {
                    this.remove(npc);
                    this.npcs.removeIndex(i);
                    CarKey carKey = this.npcCarKeys.remove(npc);
                    this.radioChannel.unregisterTransmitter(carKey);
                }
            }
            if (this.npcs.isEmpty()) {
                this.hud.showModalBriefing(
                    "ATTENTION",
                    "If you are making a repeat attack, make sure to open the car before its too late! (You'll only can if you copied signal the rigth way)" +
                    "\n\nIf you did jamming the right way, car should already be open!" +
                    "\n\nOnce the car is open you should search for the documents",
                    () -> {
                        this.addTextLabel(
                            new ObjectiveText(
                                3,
                                "Find the documents inside the car!"
                            )
                        );
                        this.waitToOpenCarTimer.start();
                        this.waitToOpenCarTimerText = new TimerText(this.waitToOpenCarTimer);
                        this.addTextLabel(
                            this.waitToOpenCarTimerText
                        );
                    }
                );
                this.removeTextLabel(this.firstPhaseTimerText);
                this.hasFirstPhaseFinished = true;
            }
        }

        this.waitToOpenCarTimer.updateTimeLeft(delta);

        if (this.waitToOpenCarTimer.hasStarted() && this.waitToOpenCarTimer.isTimeFinished() && !this.objectiveCar.isUnlocked()) {
            this.finish(Outcome.DEFEAT, "Objective car is not unlocked and its too late to unlock it.");
        }



        StaticCar plateInteractableCar = this.findPlateInteractableCar();
        if (plateInteractableCar == null) {
            if (this.seePlateMessage != null) {
                this.removeTextLabel(this.seePlateMessage);
                this.seePlateMessage = null;
            }
        } else {
            if (this.seePlateMessage == null) {
                this.seePlateMessage = new InteractText(Input.Keys.E, "See car plate");
                this.addTextLabel(this.seePlateMessage);
            }

            if (Gdx.input.isKeyJustPressed(Input.Keys.E)) {
                this.playSound(this.popSound);
                this.add(plateInteractableCar.makePlateMessage());
                this.add(getCarSymbol(plateInteractableCar, TextureRegions.EYE));
            }
        }

        StaticCar doorInteractableCar = this.findDoorInteractableCar();
        boolean canSearchDocuments =
            doorInteractableCar != null && doorInteractableCar.isUnlocked();

        if (canSearchDocuments) {
            if (this.searchDocumentsMessage == null) {
                this.searchDocumentsMessage = new InteractText(Input.Keys.F, "Search for documents");
                this.addTextLabel(this.searchDocumentsMessage);
            }
        } else if (this.searchDocumentsMessage != null) {
            this.removeTextLabel(this.searchDocumentsMessage);
            this.searchDocumentsMessage = null;
        }

        if (canSearchDocuments && Gdx.input.isKeyJustPressed(Input.Keys.F)) {
            this.playSound(this.popSound);
            if (doorInteractableCar == this.objectiveCar) {
                this.hud.showModalBriefing(
                    "Vehicle Documents",
                    "VEHICLE REGISTRATION CERTIFICATE\n" +
                        "- Registration: " + doorInteractableCar.getPlate() + "\n" +
                        "- Registered owner: Evelyn Carter\n" +
                        "- Address: 1847 Westlake Avenue, Seattle, WA 98109, USA\n\n" +
                        "NORTHSTAR DATA SYSTEMS - FACILITY ACCESS NOTICE\n" +
                        "- Project: Borealis Data Center\n" +
                        "- Site: 9200 Meridian Parkway, Ashburn, VA 20147, USA\n" +
                        "- Notice: Restricted infrastructure schematics are held in the " +
                        "Borealis archive. Authorized personnel only.",
                    () -> this.finish(
                        Outcome.VICTORY,
                        "Congratulations! You have found the documents"
                    )
                );
            } else {
                this.finish(
                    Outcome.DEFEAT,
                    "You hacked the wrong car! " +
                    "You have lost your chance to complete the job.");
            }


        }
    }

    private boolean isPlayerNearCar(Vector2 playerCenter, StaticCar car) {
        return Utilities.ObjectsCloseInRadius(
            playerCenter,
            car.getCenterCopy(),
            100f
        );
    }

    private void updateCarLockEvents() {
        Vector2 playerCenter = this.player.getCenterCopy();
        for (StaticCar car : this.cars.values()) {
            boolean isUnlocked = car.isUnlocked();
            boolean wasUnlocked = this.carLockStates.get(car);
            if (isUnlocked == wasUnlocked) {
                continue;
            }
            this.carLockStates.put(car, isUnlocked);

            TextureRegions symbolRegion = isUnlocked
                ? TextureRegions.OPEN_PADLOCK
                : TextureRegions.CLOSE_PADLOCK;
            this.add(getCarSymbol(car, symbolRegion));

            if (this.isPlayerNearCar(playerCenter, car)) {
                this.playSound(isUnlocked ? this.carUnlockSound : this.carLockSound);
            }
        }
    }

    @Override
    protected void afterEntitiesUpdated() {
        if (!this.hasFirstPhaseStarted) {
            return;
        }

        Vector2 playerCenter = this.player.getCenterCopy();
        for (Npc npc : this.npcs) {
            if (Utilities.ObjectsCloseInRadius(
                playerCenter,
                npc.getCenterCopy(),
                NPC_ALERT_RADIUS
            )) {
                this.finish(
                    Outcome.DEFEAT,
                    "You alerted a person for getting too close"
                );
                return;
            }
        }
    }

    private static Symbol getCarSymbol(StaticCar car, TextureRegions textureRegion) {
        float HeightOfPlatePortionOfCar = (float) StaticCar.BOX_HEIGHT / 4;
        float symbolDistanceX = 14f;

        float symbolPositionX = 0;
        float symbolPositionY = car.getCurrentPositionCopy().y + (HeightOfPlatePortionOfCar);
        if (car.getFacing() == Facing.LEFT){
            symbolPositionX = car.getCurrentPositionCopy().x - symbolDistanceX;
        } else if (car.getFacing() == Facing.RIGHT){
            symbolPositionX = car.getCurrentPositionCopy().x + symbolDistanceX + StaticCar.BOX_WIDTH;
        }
        Symbol newSymbol = new Symbol(textureRegion, symbolPositionX, symbolPositionY);
        newSymbol.setTimeLeft(2f);
        return newSymbol;
    }

    private Color genColor(){
        int index = MathUtils.random(0, CAR_COLORS.length - 1);
        return CAR_COLORS[index];
    }

    private String genPlate() {

        StringBuilder plate = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            plate.append(this.utilities.genRandomLetter());
        }
        plate.append(this.utilities.genRandomDigits(3));
        return plate.toString();
    }
}

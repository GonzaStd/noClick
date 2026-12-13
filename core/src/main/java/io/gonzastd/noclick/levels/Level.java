package io.gonzastd.noclick.levels;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScalingViewport;
import io.gonzastd.noclick.noclick.AudioSettings;
import io.gonzastd.noclick.noclick.CustomScaling;
import io.gonzastd.noclick.noclick.GameHud;
import io.gonzastd.noclick.noclick.labels.LabelTypes;
import io.gonzastd.noclick.noclick.labels.SelectedDeviceText;
import io.gonzastd.noclick.noclick.labels.TextLabel;
import io.gonzastd.noclick.objects.global.devices.DeviceActionResult;
import io.gonzastd.noclick.objects.types.Timerizable;
import io.gonzastd.noclick.objects.types.collidable.Collidable;
import io.gonzastd.noclick.objects.types.collidable.GameMap;
import io.gonzastd.noclick.objects.types.Drawable;
import io.gonzastd.noclick.objects.types.collidable.movable.MovableEntity;

import java.util.*;

abstract public class Level implements Disposable {
    public enum Outcome {
        DEFEAT,
        VICTORY
    }

    public static final float ORIGINAL_VIRTUAL_WIDTH = 480f;
    public static final float ORIGINAL_VIRTUAL_HEIGHT = 480f;

    private final TiledMap map;
    private final OrthogonalTiledMapRenderer mapRenderer;
    protected final OrthographicCamera camera;
    private final ScalingViewport viewport;
    protected SpriteBatch batch;
    private final Array<Drawable> drawables;
    private final Array<Collidable> collidables;
    private final Array<Timerizable> temporaries;
    private final Array<Sound> sounds;
    private String backgroundMusicPath;
    public Music backgroundMusic = null;
    public Sound victorySound;
    public Sound defeatSound;
    private float lastMusicVolume;
    private boolean isMusicMuted = false;
    private int displayedSlotIndex = -1;
    private TextLabel selectedSlotTextLabel;
    private Outcome outcome;
    private String outcomeMessage;

    protected final GameHud hud = new GameHud(this);
    private final Map<Class<? extends TextLabel>, List<TextLabel>> labels = new HashMap<>();

    protected final Player player = new Player(Level.ORIGINAL_VIRTUAL_WIDTH / 2f, Level.ORIGINAL_VIRTUAL_HEIGHT / 2f);

    public SpriteBatch getBatch() {
        return this.batch;
    }

    public Level(String mapPath){
        this.map = new TmxMapLoader().load(mapPath);
        this.mapRenderer = new OrthogonalTiledMapRenderer(this.map);
        this.batch = new SpriteBatch();
        this.camera = new OrthographicCamera();
        this.viewport = new ScalingViewport(
            new CustomScaling(),
            ORIGINAL_VIRTUAL_WIDTH,
            ORIGINAL_VIRTUAL_HEIGHT,
            this.camera
        );
        this.drawables = new Array<>();
        this.collidables = new Array<>();
        this.temporaries = new Array<>();
        this.sounds = new Array<>();

        for (LabelTypes labelType : LabelTypes.values()) {
            this.labels.put(labelType.getType(), new ArrayList<>());
        }

    }

    protected void addTextLabel(TextLabel textLabel){
        this.labels.get(textLabel.getClass()).add(textLabel);
        this.hud.updateLabelsTable(textLabel.getClass());
    }

    protected void removeTextLabel(TextLabel textLabel){
        this.labels.get(textLabel.getClass()).remove(textLabel);
        this.hud.updateLabelsTable(textLabel.getClass());

    }

    public <T extends TextLabel> List<? extends TextLabel> getTextLabels(Class<T> type) {
        List<TextLabel> labels = this.labels.get(type);
        if (labels == null) {
            return Collections.emptyList();
        } else {
            List<T> labelsCasted = new ArrayList<>(labels.size());
            for (TextLabel label : labels) {
                labelsCasted.add(type.cast(label));
                // This is for specifying the type of TextLabel
                // Like: List<ObjectiveText> instead of List<TextLabel> for all types.
            }
            return Collections.unmodifiableList(labelsCasted);
        }
    }

    private void refreshSelectedDeviceLabel() {
        int slot = this.player.getSelectedSlotIndex();
        if (slot == this.displayedSlotIndex) return;

        if (this.selectedSlotTextLabel != null) this.removeTextLabel(this.selectedSlotTextLabel);

        this.displayedSlotIndex = slot;

        int deviceNumber = this.player.getSelectedSlotIndex() + 1;
        if (deviceNumber == 1) {
            this.selectedSlotTextLabel = new SelectedDeviceText(this.player.getAvailableDevices());
        } else {
            this.selectedSlotTextLabel = new SelectedDeviceText(
                deviceNumber,
                this.player.getSelectedDevice()
            );
        }


        this.addTextLabel(this.selectedSlotTextLabel);
    }

    private void toggleMuteMusic() {
        if (this.backgroundMusic != null) {
            if (this.isMusicMuted) {
                this.backgroundMusic.setVolume(AudioSettings.getMusicVolume());
                this.isMusicMuted = false;
            } else {
                this.lastMusicVolume = this.backgroundMusic.getVolume();
                this.backgroundMusic.setVolume(0f);
                this.isMusicMuted = true;
            }
        }
    }

    protected final void playSound(Sound sound) {
        if (sound != null) {
            sound.play(AudioSettings.getSoundVolume());
        }
    }

    protected <T> T add(T object) {
        if (object == null) {
            return null;
        }

        boolean registered = false;
        if (object instanceof Drawable drawable) {
            if (!this.drawables.contains(drawable, true)) {
                this.drawables.add(drawable);
            }
            registered = true;

            if (drawable instanceof Collidable collidable) {
                if (!this.collidables.contains(collidable, true)) {
                    this.collidables.add(collidable);
                }
            }

            if (drawable instanceof Timerizable temporary && temporary.isTemporary()
                && !this.temporaries.contains(temporary, true)) {
                this.temporaries.add(temporary);
            }
        }
        if (object instanceof Sound sound) {
            if (!this.sounds.contains(sound, true)) {
                this.sounds.add(sound);
            }
            registered = true;
        }

        if (!registered) {
            throw new IllegalArgumentException("Level can only add Drawables and Sounds.");
        }
        return object;
    }

    protected <T> void addAll(Array<? extends T> objects) {
        if (objects != null) {
            for (T object : objects) {
                this.add(object);
            }
        }
    }

    /**
     * Unregisters an object and releases its owned resources if it was registered.
     */
    protected boolean remove(Object object) {
        if (object == null) {
            return false;
        }

        boolean removed = false;
        if (object instanceof Drawable drawable) {
            removed |= this.drawables.removeValue(drawable, true);
            if (drawable instanceof Collidable collidable) {
                removed |= this.collidables.removeValue(collidable, true);
            }
            if (drawable instanceof Timerizable temporary) {
                removed |= this.temporaries.removeValue(temporary, true);
            }
        }
        if (object instanceof Sound sound) {
            removed |= this.sounds.removeValue(sound, true);
        }

        if (removed && object instanceof Disposable disposable) {
            disposable.dispose();
        }
        return removed;
    }

    protected OrthogonalTiledMapRenderer getMapRenderer() {
        return this.mapRenderer;
    }

    protected TiledMap getMap() {
        return this.map;
    }

    private void updateMovableEntities(float delta) {
        for (int i = 0; i < this.collidables.size; i++) {
            Collidable collidable = this.collidables.get(i);
            if (collidable instanceof MovableEntity movableEntity) {
                movableEntity.update(delta, this.collidables);
            }
        }
    }

    abstract protected void initializeLevel();

    protected void setBackgroundMusicPath(String musicPath) {
        this.backgroundMusicPath = musicPath;
    }

    public void initialize(){
        this.initializeLevel();
        if (this.backgroundMusicPath != null) {
            this.backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal(this.backgroundMusicPath));
            this.backgroundMusic.setLooping(true);
            this.backgroundMusic.setVolume(io.gonzastd.noclick.noclick.AudioSettings.getMusicVolume());
            this.lastMusicVolume = io.gonzastd.noclick.noclick.AudioSettings.getMusicVolume();
            this.isMusicMuted = false;
            this.backgroundMusic.play();
        }
        this.defeatSound = Gdx.audio.newSound(Gdx.files.internal("sounds/defeat_sound.mp3"));
        this.victorySound = Gdx.audio.newSound(Gdx.files.internal("sounds/victory_sound.wav"));

        this.player.initializeInventory();
        this.add(this.player);
    }

    public void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.15f, 1f);

        this.mapRenderer.setView(this.camera);

        this.batch.setProjectionMatrix(this.camera.combined);
        this.batch.begin();

        Array<Collidable> depthSortedCollidables = new Array<>();
        for (Drawable drawable : this.drawables) {
            if (drawable instanceof GameMap) {
                drawable.draw(this.batch);
            } else if (drawable instanceof Collidable collidable) {
                depthSortedCollidables.add(collidable);
            }
        }

        depthSortedCollidables.sort((first, second) ->
            Float.compare(second.getBounds().y, first.getBounds().y)
        );
        for (Collidable collidable : depthSortedCollidables) {
            collidable.draw(this.batch);
        }

        for (Drawable drawable : this.drawables) {
            if (!(drawable instanceof Collidable)) {
                drawable.draw(this.batch);
            }
        }

        this.batch.end();
        this.refreshSelectedDeviceLabel();
        this.hud.draw();
    }

    protected abstract void updateLevel(float delta);

    protected void afterEntitiesUpdated() {}

    protected final void finish(Outcome outcome, String message) {
        switch (outcome) {
            case DEFEAT -> this.playSound(this.defeatSound);
            case VICTORY -> this.playSound(this.victorySound);
        }
        this.outcome = Objects.requireNonNull(outcome);
        this.outcomeMessage = message;

    }

    public final Optional<Outcome> getOutcome() {
        return Optional.ofNullable(this.outcome);
    }

    public final void showExitConfirmation(Runnable onConfirm) {
        this.hud.showModalConfirmation(
            "Return to menu?",
            "Are you sure you wanna do this? You'll lose all your progress.",
            onConfirm
        );
    }

    public final String getOutcomeMessage() {
        return this.outcomeMessage;
    }

    public void update(float delta) {
        if (Gdx.input.isKeyJustPressed(Input.Keys.M)){
            this.toggleMuteMusic();
        }
        if (this.hud.isModalOpen()) {
            this.hud.act(delta);
            return;
        }
        Optional<DeviceActionResult> potentialDeviceResult = this.player.handleInput();
        if (potentialDeviceResult.isPresent()) {
            this.hud.showNotification(potentialDeviceResult.get().executionMessage());
            Optional<String> potentialOutcomeMessage = potentialDeviceResult.get().outcomeMessage();
            if (potentialOutcomeMessage.isPresent())
                this.hud.showOutcomeNotification(potentialOutcomeMessage.get());
        }
        this.hud.act(delta);
        this.updateLevel(delta);
        if (this.hud.isModalOpen()) {
            return;
        }
        this.updateMovableEntities(delta);
        this.afterEntitiesUpdated();

        float pixelsPerUnit = this.getPixelsPerUnit();

        float cameraX = Math.round(
            this.player.getCurrentPositionCopy().x * pixelsPerUnit
        ) / pixelsPerUnit;

        float cameraY = Math.round(
            this.player.getCurrentPositionCopy().y * pixelsPerUnit
        ) / pixelsPerUnit;

        this.camera.position.set(cameraX, cameraY, 0);
        this.camera.update();
        if (this.temporaries.size > 0) {
            for (int i = this.temporaries.size - 1; i >= 0; i--) {
                Timerizable temporary = this.temporaries.get(i);
                temporary.updateTimeLeft(delta);

                if (temporary.getTimeLeft() <= 0) {
                    if (temporary instanceof Drawable temporaryDrawable) {
                        this.remove(temporaryDrawable);
                    }

                }
            }
        }


    }

    public void resize(int width, int height) {
        boolean centerCamera = true;
        this.viewport.update(width, height, centerCamera);
        this.camera.update();
        this.hud.updateViewport(width, height, centerCamera);
    }

    protected float getPixelsPerUnit() {
        return (float) this.viewport.getScreenWidth()
            / this.viewport.getWorldWidth();
    }

    private void disposeArray(Array<?> disposables, Set<Object> disposedObjects) {
        if (disposables != null){
            for (int i = 0; i < disposables.size; i++) {
                Object object = disposables.get(i);
                if (object instanceof Disposable disposable && disposedObjects.add(object)) {
                    disposable.dispose();
                }
            }
        }
    }

    @Override
    public void dispose() {
        Set<Object> disposedObjects = Collections.newSetFromMap(new IdentityHashMap<>());
        this.mapRenderer.dispose();
        this.map.dispose();
        this.disposeArray(this.drawables, disposedObjects);
        this.disposeArray(this.sounds, disposedObjects);
        if (this.backgroundMusic != null) {
            this.backgroundMusic.dispose();
        }
        this.batch.dispose();
        this.hud.dispose();
    }

}

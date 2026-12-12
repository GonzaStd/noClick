package io.gonzastd.noclick.levels.level1;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import io.gonzastd.noclick.noclick.Constants;
import io.gonzastd.noclick.noclick.assets.Fonts;
import io.gonzastd.noclick.noclick.assets.Textures;
import io.gonzastd.noclick.noclick.Utilities;
import io.gonzastd.noclick.objects.attributes.Facing;
import io.gonzastd.noclick.objects.global.ReadOnlyVector2;
import io.gonzastd.noclick.objects.global.radio.RadioSignal;
import io.gonzastd.noclick.objects.global.radio.RadioReceiver;
import io.gonzastd.noclick.objects.types.collidable.static_.StaticEntity;
import io.gonzastd.noclick.objects.types.shape.Circle;
import io.gonzastd.noclick.objects.types.text.Text;

public class StaticCar extends StaticEntity implements RadioReceiver {
    protected static final int SPRITE_WIDTH = 3* Constants.TILE_SIZE_IN_PIXELS;
    protected static final int SPRITE_HEIGHT = 2* Constants.TILE_SIZE_IN_PIXELS;

    protected static final int BOX_WIDTH = 38;
    protected static final int BOX_HEIGHT = 24;

    /*private static final float[] RIGHT_BOUNDS_VERTICES = new float[] { // still not used
        -0.5f, 0f,
        -0.5f, -17f,
        4f, -17f,
        7f, -23f,
        21.5f, -23f,
        27.5f, -17f,
        35.5f, -17f,
        35.5f, 0f
    };
    private static final float[] LEFT_BOUNDS_VERTICES = new float[] { // still not used
        0.5f, 0f,
        0.5f, -17f,
        -4f, -17f,
        -7f, -23f,
        -21.5f, -23f,
        -27.5f, -17f,
        -35.5f, -17f,
        -35.5f, 0f
    };*/

    public static final float SIGNAL_RANGE = 150f;

    private final Sprite bodySprite;
    private final Sprite detailsSprite;
    private Circle circle;

    private final String plate;
    private final int parkingSlotId;
    private final String keycode;
    private boolean isUnlocked = false;
    private boolean showSignalScope = false;

    public StaticCar(
        float startX,
        float startY,
        Facing facing,
        Color color,
        String plate,
        int parkingSlotId,
        String keycode
    ) {
        super(
            startX,
            startY,
            StaticCar.SPRITE_WIDTH,
            StaticCar.SPRITE_HEIGHT,
            StaticCar.BOX_WIDTH,
            StaticCar.BOX_HEIGHT,
            facing
        );
        if (plate.length() != 6) {
            throw new IllegalArgumentException("Plate should be 6 characters long. It instead it is " + plate.length()
                + "chars long (" + plate + "), " + this);
        } else {
            this.plate = plate;
        }
        this.parkingSlotId = parkingSlotId;

        if (facing != Facing.RIGHT && facing != Facing.LEFT) {
            throw new IllegalArgumentException("StaticCar only supports horizontal facings for the moment");
        }

        Color colorTint = new Color(color);

        this.bodySprite = new Sprite(Textures.CAR_BODY.getRegion());
        this.bodySprite.setColor(colorTint);

        this.detailsSprite = new Sprite(Textures.CAR_DETAILS.getRegion());


        this.syncSpritePosition(this.bodySprite, this.detailsSprite);
        this.checkAndApplyFacingFlip(this.bodySprite, this.detailsSprite);

        this.keycode = keycode;
    }

    public void setShowSignalScope(boolean showSignalScope) {
        this.showSignalScope = showSignalScope;
        if (showSignalScope && Constants.DEBUG && this.circle == null) {
            ReadOnlyVector2 readOnlyCenter = this.getSyncedReadOnlyCenter();
            Color circleColor = Color.BLUE;
            circleColor.a = 0.1f;
            this.circle = new Circle(
                new Vector2(readOnlyCenter.getX(), readOnlyCenter.getY()),
                StaticCar.SIGNAL_RANGE,
                circleColor,
                Textures.CAR_SIGNAL_CIRCLE
            );
        }
     }

    public int getParkingSlotId(){
        return this.parkingSlotId;
    }

    public void draw(SpriteBatch batch) {
        this.bodySprite.draw(batch);
        this.detailsSprite.draw(batch);
        if (this.showSignalScope && Constants.DEBUG) {
            this.circle.draw(batch);
        }
    }


    public String getPlate() {
        return this.plate;
    }

    public Text makePlateMessage() {
        Text plateMessage = new Text(this.getPlate(), Fonts.PLATES.getFont(), 3f);

        plateMessage.createBackground(Color.WHITE, 20f);
        plateMessage.setTextColor(Color.BLACK);
        plateMessage.centerPosition();

        float x = plateMessage.getCurrentPositionCopy().x;
        float y = Level1.ORIGINAL_VIRTUAL_HEIGHT - plateMessage.getBoxHeight();
        plateMessage.setPosition(x, y);
        return plateMessage;
    }

    public boolean isUnlocked() {
        return this.isUnlocked;
    }

    public String getKeycode() {
        return this.keycode;
    }

    @Override
    public void receive(RadioSignal signal) {
        if (!RadioSignal.OPEN.equals(signal.command()) && !RadioSignal.CLOSE.equals(signal.command())) {
            return;
        }
        Vector2 signalPosition = new Vector2(
            signal.requireFloat(RadioSignal.SOURCE_X),
            signal.requireFloat(RadioSignal.SOURCE_Y)
        );
        String keycode = signal.requireString(RadioSignal.KEYCODE);
        if (RadioSignal.OPEN.equals(signal.command())) {
            this.open(keycode, signalPosition);
        } else {
            this.close(keycode, signalPosition);
        }
    }

    @Override
    public ReadOnlyVector2 getRadioPosition() {
        return this.getSyncedReadOnlyCenter();
    }

    public void open(String incomingKeycode, Vector2 keyPositionCopied) {
        if (this.canRespondToKey(incomingKeycode, keyPositionCopied) ) {
            this.isUnlocked = true;
            System.out.println(this.getPlate() + " opened");
        } else {
            System.out.println(this.getPlate() + " tried to open and failed");
        }
    }

    public void close(String incomingKeycode, Vector2 keyPositionCopied) {
        if (this.canRespondToKey(incomingKeycode, keyPositionCopied) ) {
            this.isUnlocked = false;
            System.out.println(this.getPlate() + " closed");
        } else {
            System.out.println(this.getPlate() + " tried to close and failed");
        }
    }


    private boolean canRespondToKey(String incomingKeycode, Vector2 keyPositionCopied) {
        if (keyPositionCopied == null || !this.keycode.equals(incomingKeycode)) {
            return false;
        }
        return Utilities.ObjectsCloseInRadius(keyPositionCopied, this.getCenterCopy(), StaticCar.SIGNAL_RANGE);
    }
}

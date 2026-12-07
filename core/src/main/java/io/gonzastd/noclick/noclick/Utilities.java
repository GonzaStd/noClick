package io.gonzastd.noclick.noclick;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Polygon;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import io.gonzastd.noclick.objects.types.Drawable;

import java.util.Random;

public class Utilities {
    private final Random r;

    public Utilities(){
        this.r = new Random();
    }

    public static Texture buildColoredPixel(Color color) {
        Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pixmap.setColor(color);
        pixmap.fill();
        Texture pixel = new Texture(pixmap);
        pixmap.dispose();
        return pixel;
    }

    private static Texture drawPolygon(Color color, SpriteBatch batch, Polygon polygon) {
        Texture pixel = Utilities.buildColoredPixel(color);

        float[] vertices = polygon.getTransformedVertices();
        int count = vertices.length;

        batch.setColor(Color.WHITE);

        for (int i = 0; i < count; i += 2) {
            int next = (i + 2) % count;

            float x1 = vertices[i];
            float y1 = vertices[i + 1];

            float x2 = vertices[next];
            float y2 = vertices[next + 1];

            float dx = x2 - x1;
            float dy = y2 - y1;

            float length = (float) Math.sqrt(dx * dx + dy * dy);
            float angle = (float) Math.toDegrees(Math.atan2(dy, dx));

            batch.draw(
                pixel,
                x1, y1,
                0, 0,
                length, 1f,
                1f, 1f,
                angle,
                0, 0,
                1, 1,
                false, false
            );
        }
        return pixel; // For disposing
    }

    public static Drawable buildDrawablePolygon(Color color, Polygon polygon) {
        return new Drawable() {
            Texture texture;
            @Override
            public void draw(SpriteBatch batch) {
                this.texture = Utilities.drawPolygon(color, batch, polygon);
            }

            @Override
            public void setPosition(float x, float y) {

            }

            @Override
            public Vector2 getCurrentPositionCopy() {
                return null;
            }

            @Override
            public void dispose() {
                this.texture.dispose();
            }
        };
    }

    public static boolean isInClosedInterval(int n, int min, int max){ // n ∈ [min, max] ? true/false
        return n <= min || n >= max;
    }

    public static boolean ObjectsCloseInRadius(Vector2 firstObjectCenter, Vector2 secondObjectCenter, float radiusDistance) {
        return firstObjectCenter.dst(secondObjectCenter) <= radiusDistance;
        // Answers: is secondObject inside the provided radius of distance from firstObject ?
    }

    public static boolean ObjectsCloseInAxis(Vector2 firstObjectCenter,
                                             Vector2 secondObjectCenter,
                                             float radiusDistance,
                                             Character axisChar,
                                             Rectangle secondObjectBox) {
        boolean isFirstObjCloseToSecond;
        boolean isFirstObjBetweenSecondOne;

        switch (axisChar) {
            case 'x' :
                boolean isCloseInX = Math.abs(firstObjectCenter.x - secondObjectCenter.x) <= radiusDistance;
                isFirstObjBetweenSecondOne = Math.abs(firstObjectCenter.y - secondObjectCenter.y) <= secondObjectBox.getHeight()/2;
                isFirstObjCloseToSecond = isCloseInX && isFirstObjBetweenSecondOne;
                break;
            case 'y':
                boolean isCloseInY = Math.abs(firstObjectCenter.y - secondObjectCenter.y) <= radiusDistance;
                isFirstObjBetweenSecondOne = Math.abs(firstObjectCenter.x - secondObjectCenter.x) <= secondObjectBox.getWidth()/2;
                isFirstObjCloseToSecond = isCloseInY && isFirstObjBetweenSecondOne;
                break;
            default:
                throw new IllegalArgumentException("Character \"" + axisChar + "is not an axis. Use \"x\" or \"y\".");
        }

        return isFirstObjCloseToSecond;
        // Answers: is secondObject inside the provided radius of distance from firstObject in the axisChar axis ?
        // and: is it between the
    }

    public static boolean ObjectsCloseInAxis(Vector2 firstObjectCenter,
                                             Vector2 secondObjectCenter,
                                             float radiusDistance,
                                             Character axisChar) {
        boolean isFirstObjCloseToSecond;

        isFirstObjCloseToSecond = switch (axisChar) {
            case 'x' -> Math.abs(firstObjectCenter.x - secondObjectCenter.x) <= radiusDistance;
            case 'y' -> Math.abs(firstObjectCenter.y - secondObjectCenter.y) <= radiusDistance;
            default ->
                throw new IllegalArgumentException("Character \"" + axisChar + "is not an axis. Use \"x\" or \"y\".");
        };

        return isFirstObjCloseToSecond;
        // Answers: is secondObject inside the provided radius of distance from firstObject in the axisChar axis ?
    }

    public char genRandomLetter() {
        char[] letters = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

        return letters[this.r.nextInt(letters.length)];
    }

    public String genRandomDigits(int numberOfDigits){
        double n = this.r.nextDouble();
        int number = (int) (n * Math.pow(10, numberOfDigits));

        return String.format("%0" + ( (int) numberOfDigits) + "d", number); // cast to int to avoid misuse
    }

    public int genRandomNumberInClosedInterval(int min, int max) {
        return this.r.nextInt(max - min + 1) + min;
    }
}

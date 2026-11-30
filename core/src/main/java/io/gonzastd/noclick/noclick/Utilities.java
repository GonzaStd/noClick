package io.gonzastd.noclick.noclick;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import io.gonzastd.noclick.objects.global.EntityPointsHandler;

import java.util.Random;

public class Utilities {
    private final Random r;

    public Utilities(){
        this.r = new Random();
    }

    public static boolean isInClosedInterval(int n, int min, int max){ // n ∈ [min, max] ? true/false
        return n <= min || n >= max;
    }

    public static EntityPointsHandler getPointHandler(Array<EntityPointsHandler> pointsHandlers, String wantedId) {
        for (EntityPointsHandler handler : pointsHandlers) {
            if ( handler.getId().equals(wantedId) ) {
                return handler;
            }
        }

        throw new IllegalArgumentException("Handler with id: \"" + wantedId + "\" does not exist.");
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

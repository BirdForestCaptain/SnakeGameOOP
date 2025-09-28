package utils;

import board.Board;
import coordinates.Coordinates;
import entities.Entity;

import java.util.Random;

public final class BoardUtils {
    private static final Random random = new Random();
    private BoardUtils() {}

    public static Coordinates generateRandomCoordinates(Board board) {
        int size = board.getHeight();
        if (size <= 0)
            throw new IllegalArgumentException("Size cannot be negative");
        int maxIndex = size - 1;
        int rX = random.nextInt(maxIndex + 1);
        int rY = random.nextInt(maxIndex + 1);
        return new Coordinates(rX, rY);
    }

}



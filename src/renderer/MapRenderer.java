package renderer;

import board.Board;
import coordinates.Coordinates;

public class MapRenderer {

    private static final String RESET = "\u001B[0m";
    private static final String WHITE_BG = "\u001B[47m";
    private static final String BLACK = "\u001B[30m";
    private static final String CELL_BG = WHITE_BG + BLACK;
    private final EntityRenderer entityRenderer = new EntityRenderer();

    public void render(Board board) {
        System.out.print("    ");
        for (int col = 0; col < board.getWidth(); col++) {
            System.out.printf("%2d ", col);
        }
        System.out.println();

        System.out.print("   +");
        for (int col = 0; col < board.getWidth(); col++) {
            System.out.print("---");
        }
        System.out.println("+");

        for (int row = 0; row < board.getHeight(); row++) {
            System.out.printf("%2d |", row);
            for (int col = 0; col < board.getWidth(); col++) {
                Coordinates coord = new Coordinates(row, col);
                String symbol = board.getEntity(coord)
                        .map(entity -> entityRenderer.getSymbol(entity, coord)) // передаем координаты
                        .orElse(" ");; // пустое место без фона, т.к. эмодзи иначе сдвигают
                System.out.print(CELL_BG);
                if (symbol.equals(" ")) {
                    System.out.print("   "); // пустая клетка — 3 пробела
                } else {
                    System.out.printf(" %s ", symbol); // эмодзи по центру в 3 символа
                }
                System.out.print(RESET);
            }
            System.out.println("|");
        }
        System.out.print("   +");
        for (int col = 0; col < board.getWidth(); col++) {
            System.out.print("---");
        }
        System.out.println("+");
    }

}
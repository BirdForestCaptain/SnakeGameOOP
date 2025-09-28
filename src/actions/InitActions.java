package actions;

import board.Board;
import coordinates.Coordinates;
import entities.Food;
import entities.Snake;
import utils.BoardUtils;

public class InitActions {
    private final Board board;

    public InitActions(Board board) {
        this.board = board;
    }

    public Snake createRandomSnake() {
        Coordinates coord;
        do {
            coord = BoardUtils.generateRandomCoordinates(board);
        } while (!board.isCellFree(coord));
        Snake snake = new Snake(coord);
        board.setEntity(coord, snake);
        return snake;
    }
    public Food createRandomFood(Snake snake) {
        Coordinates coord;
        do {
            coord = BoardUtils.generateRandomCoordinates(board);
        } while (!board.isCellFree(coord) || snake.getBody().contains(coord));

        Food food = new Food(coord);
        board.setEntity(coord, food);
        return food;
    }

}


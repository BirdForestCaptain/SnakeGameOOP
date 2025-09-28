import actions.InitActions;
import board.Board;
import coordinates.Coordinates;
import directions.Direction;
import entities.Food;
import entities.Snake;
import renderer.MapRenderer;
import java.util.*;

public class Game {
    private Board board;
    private Snake snake;
    private Food food;
    private boolean isRunning;
    private Scanner scanner = new Scanner(System.in);
    MapRenderer renderer;
    InitActions init;

    public Game() {
        board = new Board();
        init= new InitActions(board);

        snake = init.createRandomSnake();
        food = init.createRandomFood(snake);

        isRunning = true;
        renderer = new MapRenderer();
    }

    public void inputDirection() {
        System.out.print("Enter direction (WASD): ");
        String input = scanner.nextLine().toUpperCase();
        switch (input) {
            case "W":
                snake.setDirection(Direction.UP);
                break;
            case "S":
                snake.setDirection(Direction.DOWN);
                break;
            case "A":
                snake.setDirection(Direction.LEFT);
                break;
            case "D":
                snake.setDirection(Direction.RIGHT);
                break;
        }
    }
    public void run() {
        while (isRunning) {
            clearConsole();
            renderer.render(board);
            inputDirection();
              update();
        }
    }
    private void update() {
        Coordinates oldHead = snake.getBody().getFirst();
        Coordinates oldTail = snake.getBody().getLast();
        board.removeEntity(oldHead);
        board.removeEntity(oldTail);
        snake.makeMove();
        Coordinates head = snake.getHead();

        if (head.getRow() < 0 || head.getRow() >= board.getHeight()
            || head.getColumn() < 0 || head.getColumn() >= board.getWidth()) {
            isRunning = false;
            System.out.println("Game Over! Hit wall.");
            return;
        }

        if (snake.checkSelfCollision()) {
            isRunning = false;
            System.out.println("Game Over! Hit yourself.");
            return;
        }

        if (head.equals(food.getCoordinates())) {
            snake.grow();
            board.removeEntity(food.getCoordinates());
            food = init.createRandomFood(snake);
        }
        for (Coordinates part : snake.getBody()) {
            board.setEntity(part, snake);
        }
    }
    private void clearConsole() {
        try {
            if (System.getProperty("os.name").contains("Windows"))
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            else
                System.out.print("\033[H\033[2J");
            System.out.flush();
        } catch (Exception e) {
            System.out.println("Cannot clear console");
        }
    }
    }


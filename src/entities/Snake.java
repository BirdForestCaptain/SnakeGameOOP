package entities;

import coordinates.Coordinates;
import directions.Direction;

import java.util.LinkedList;

public class Snake extends Creature {

    private LinkedList<Coordinates> body;
    private Direction direction;
    private boolean grow;

    public Snake(Coordinates startPosition) {
        super(startPosition);
        body = new LinkedList<>();
        body.add(startPosition);
        direction = Direction.RIGHT;
        grow = false;
    }
    @Override
    public void makeMove() {
        Coordinates head = body.getFirst();
        Coordinates newHead = new Coordinates(head.getRow() + direction.dx, head.getColumn() + direction.dy);
        body.addFirst(newHead);
        if (!grow) {
            body.removeLast();
        } else {
            grow = false;
        }
    }

    public void setDirection(Direction newDirection) {
        if ((direction == Direction.UP && newDirection == Direction.DOWN) ||
            (direction == Direction.DOWN && newDirection == Direction.UP) ||
            (direction == Direction.LEFT && newDirection == Direction.RIGHT) ||
            (direction == Direction.RIGHT && newDirection == Direction.LEFT)) {
            return;
        }
        direction = newDirection;
    }

    public void grow() {
        grow = true;
    }

    public Coordinates getHead() {
        return body.getFirst();
    }

    public boolean checkSelfCollision() {
        Coordinates head = getHead();
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        return false;
    }

    public LinkedList<Coordinates> getBody() {
        return body;
    }
}

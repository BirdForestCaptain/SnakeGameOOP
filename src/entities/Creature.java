package entities;

import coordinates.Coordinates;

public abstract class Creature extends Entity {
    public Creature(Coordinates coordinates) {
        super(coordinates);
    }
    public abstract void makeMove();
}

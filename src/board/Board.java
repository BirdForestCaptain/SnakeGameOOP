package board;

import coordinates.Coordinates;
import entities.Entity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;


public class Board {
    private final int height;
    private final int width;
    private final int ROW = 13;
    private final int COLUMN = 13;

    private final Map<Coordinates, Entity> entities = new HashMap<>();

    public Board() {
        this.width = ROW;
        this.height = COLUMN;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public boolean isCellFree(Coordinates coordinates) {
        return !entities.containsKey(coordinates);
    }

    public void setEntity(Coordinates coordinates, Entity entity) {
        entity.setCoordinates(coordinates);
        entities.put(coordinates, entity);
    }

    public Optional<Entity> getEntity(Coordinates coordinates) {
        if (coordinates == null) {
            throw new IllegalArgumentException("Coordinates cannot be null");
        }
        return Optional.ofNullable(entities.get(coordinates));
    }

    public void removeEntity(Coordinates coordinates) {
        entities.remove(coordinates);
    }

}

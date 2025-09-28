package renderer;

import coordinates.Coordinates;
import entities.Entity;
import entities.Food;
import entities.Snake;

import java.util.HashMap;
import java.util.Map;

public class EntityRenderer {
    private static final Map<Class<? extends Entity>, String> entitySymbols = new HashMap<>();

    public EntityRenderer() {
        entitySymbols.put(Snake.class, "\uD83D\uDC3A"); // 🐺 Волк (Predator)
        entitySymbols.put(Food.class, "\uD83C\uDF3F"); // 🌿 Трава (Grass)
    }

    public String getSymbol(Entity entity, Coordinates coord) {
        if (entity instanceof Snake) {
            Snake snake = (Snake) entity;
            if (coord.equals(snake.getHead())) {
                return "\uD83D\uDC3A"; // 🐺 Голова
            } else {
                return "\u25A0"; // ◼️ Тело
            }
        }
        return entitySymbols.getOrDefault(entity.getClass(), "?");
    }
}

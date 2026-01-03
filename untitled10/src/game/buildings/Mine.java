package game.buildings;

import game.resources.ResourceManager;
import game.resources.ResourceType;

public class Mine extends Building {

    public Mine() {
        this.cost = 100;
        this.constructionTime = 2;
    }

    @Override
    public void produce(ResourceManager manager) {
        manager.add(ResourceType.PIERRE, 10);
        manager.add(ResourceType.OR, 5);
    }
}

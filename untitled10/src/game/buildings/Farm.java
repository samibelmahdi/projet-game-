package game.buildings;

import game.resources.ResourceManager;
import game.resources.ResourceType;

public class Farm extends Building {

    public Farm() {
        this.cost = 50;
        this.constructionTime = 1;
    }

    @Override
    public void produce(ResourceManager manager) {
        manager.add(ResourceType.NOURRITURE, 15);
    }
}

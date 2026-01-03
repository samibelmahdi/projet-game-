package game.buildings;

import game.resources.ResourceManager;
import game.resources.ResourceType;

public class CommandCenter extends Building {

    public CommandCenter() {
        this.cost = 200;
        this.constructionTime = 3;
    }

    @Override
    public void produce(ResourceManager manager) {
        manager.add(ResourceType.OR, 5);
        manager.add(ResourceType.NOURRITURE, 5);
    }
}

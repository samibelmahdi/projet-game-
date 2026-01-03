package game.buildings;

import game.resources.ResourceManager;

public abstract class Building {

    protected int cost;
    protected int constructionTime;

    public abstract void produce(ResourceManager manager);
}

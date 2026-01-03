package game.buildings;

import game.resources.ResourceManager;

public class TrainingCamp extends Building {

    public TrainingCamp() {
        this.cost = 150;
        this.constructionTime = 3;
    }

    @Override
    public void produce(ResourceManager manager) {
        // ينتج وحدات لاحقًا
    }
}

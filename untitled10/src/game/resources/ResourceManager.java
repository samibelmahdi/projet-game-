package game.resources;

import java.util.HashMap;
import java.util.Map;

public class ResourceManager {

    private Map<ResourceType, Integer> resources = new HashMap<>();

    public ResourceManager() {
        for (ResourceType type : ResourceType.values()) {
            resources.put(type, 100);
        }
    }

    public void add(ResourceType type, int amount) {
        resources.put(type, resources.get(type) + amount);
    }

    public int get(ResourceType type) {
        return resources.get(type);
    }

    public void printResources() {
        System.out.println("Resources: " + resources);
    }
}

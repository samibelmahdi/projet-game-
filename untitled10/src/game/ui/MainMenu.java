package game.ui;
import game.core.GameEngine;
public class MainMenu {
    public static void main(String[] args) {
        System.out.println("=== MAIN MENU ===");
        System.out.println("1. New Game");

        GameEngine engine = new GameEngine();
        engine.start();
    }
}

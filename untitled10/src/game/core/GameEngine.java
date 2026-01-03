package game.core;

import game.map.GameMap;
import game.units.*;
import game.combat.CombatSystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GameEngine {

    private GameMap map;
    private List<Unit> units;
    private int currentUnitIndex;
    private Scanner scanner;

    public GameEngine() {
        map = new GameMap(5, 5);
        units = new ArrayList<>();
        scanner = new Scanner(System.in);
        currentUnitIndex = 0;

        Unit soldier = new Soldier();
        soldier.setPosition(0, 0);

        Unit archer = new Archer();
        archer.setPosition(4, 0);

        Unit cavalry = new Cavalry();
        cavalry.setPosition(2, 4);

        units.add(soldier);
        units.add(archer);
        units.add(cavalry);
    }

    public void start() {
        System.out.println("🎮 بدء اللعبة");

        while (!isGameOver()) {

            Unit current = units.get(currentUnitIndex);

            if (!current.isAlive()) {
                nextTurn();
                continue;
            }

            map.printMap(units);

            System.out.println("\nدور: "
                    + current.getClass().getSimpleName()
                    + " | HP: " + current.getHp());

            System.out.println("w a s d : حركة | f : هجوم | q : خروج");

            char input = scanner.next().charAt(0);

            if (input == 'q') {
                break;
            }

            if (input == 'f') {
                handleAttack(current);
            } else {
                SimpleMovementSystem.move(current, input, map, units);
            }

            removeDeadUnits();
            nextTurn();
        }

        System.out.println("🏆 انتهت اللعبة");
    }

    private void handleAttack(Unit attacker) {
        for (Unit target : units) {
            if (target != attacker && target.isAlive()) {
                CombatSystem.attack(attacker, target);
            }
        }
    }

    private void removeDeadUnits() {
        units.removeIf(u -> !u.isAlive());
        if (currentUnitIndex >= units.size()) {
            currentUnitIndex = 0;
        }
    }

    private void nextTurn() {
        if (!units.isEmpty()) {
            currentUnitIndex = (currentUnitIndex + 1) % units.size();
        }
    }

    private boolean isGameOver() {
        return units.size() <= 1;
    }
}
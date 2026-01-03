package game.units;

public class Soldier extends Unit {

    public Soldier() {
        super(120, 15, 8); // hp, attack, defense
        this.damage = 15;
        this.range = 1;   // melee
    }
}

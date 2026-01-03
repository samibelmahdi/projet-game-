package game.units;

public class Cavalry extends Unit {

    public Cavalry() {
        super(150, 18, 10); // hp, attack, defense
        this.damage = 18;
        this.range = 1;    // melee
    }
}

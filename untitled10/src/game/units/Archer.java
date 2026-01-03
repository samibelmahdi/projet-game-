package game.units;

public class Archer extends Unit {

    public Archer() {
        super(80, 12, 3); // hp, attack, defense
        this.damage = 10;
        this.range = 3;   // ranged attack
    }
}

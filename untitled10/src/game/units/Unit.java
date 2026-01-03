package game.units;

public abstract class Unit {
    protected int hp;
    protected int attack;
    protected int defense;

    protected int x;
    protected int y;
    protected int range = 1;
    protected int damage = 10;

    public Unit() {
        this.hp = 100;
        this.attack = 10;
        this.defense = 5;
    }

    public Unit(int hp, int attack, int defense) {
        this.hp = hp;
        this.attack = attack;
        this.defense = defense;
    }

    public int getHp() { return hp; }
    public int getAttack() { return attack; }
    public int getDefense() { return defense; }

    public int getRange() { return range; }
    public int getDamage() { return damage; }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() { return x; }
    public int getY() { return y; }

    public void takeDamage(int damage) {
        hp -= damage;
        if (hp < 0) hp = 0;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() +
                " [HP=" + hp +
                ", ATK=" + attack +
                ", DEF=" + defense +
                ", DMG=" + damage +
                ", RNG=" + range +
                ", POS=(" + x + "," + y + ")]";
    }
}

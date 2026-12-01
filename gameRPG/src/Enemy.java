public abstract class Enemy extends Character {
    public Enemy(String name, int hp, int attack, int defense) {
        super(name, hp, attack, defense);
    }

    // completely abstract class and methods created for all future mobs
    public abstract void taunt();

    public abstract int dropExperience();

    public abstract int dropCoins();

    public abstract boolean isElite();
}

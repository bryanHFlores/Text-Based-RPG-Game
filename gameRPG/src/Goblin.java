import java.util.Random;

public class Goblin extends Enemy {
    private boolean isElite;

    // delegate to 2nd constructor
    public Goblin() {
        this(false);// sets the default as non elite
    }

    public Goblin(boolean isElite) {
        super("", 0, 0, 0); // temp values

        this.isElite = isElite;// initializes the goblins status

        // sets the stats
        if (isElite) {
            this.name = "Elite Goblin";
            this.hp = 100;
            this.attack = getRandomStat(20, 30);
            this.defense = 10;
        } else {
            this.name = "Goblin";
            this.hp = 50;
            this.attack = getRandomStat(10, 20);
            this.defense = 5;
        }
    }

    // taunt based on its state
    @Override
    public void taunt() {
        if (isElite) {
            System.out.println(name + ": 'I'm much stronger than the others!'");
        } else {
            System.out.println(name + ": 'You can't defeat me!'");
        }
    }

    // drops exp based on its state
    @Override
    public int dropExperience() {
        return isElite ? 150 : 50;
    }

    // drops coins based on its state
    @Override
    public int dropCoins() {
        return isElite ? 100 : 40;
    }

    // i prefer rng when enemies attack rather then a single value
    private static int getRandomStat(int min, int max) {
        Random random = new Random();
        return random.nextInt((max - min) + 1) + min;
    }

    @Override
    public boolean isElite() {
        return this.isElite;
    }
}

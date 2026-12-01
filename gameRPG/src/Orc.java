import java.util.Random;

public class Orc extends Enemy {
    private boolean isElite;

    // delegate to 2nd constructor
    public Orc() {
        this(false);// regular orc
    }

    public Orc(boolean isElite) {
        super("", 0, 0, 0);// temp values

        this.isElite = isElite;

        // set up stats
        if (isElite) {
            this.name = "Elite Orc";
            this.hp = 150;
            this.attack = getRandomStat(30, 40);
            this.defense = 25;
        } else {
            this.name = "Orc";
            this.hp = 100;
            this.attack = getRandomStat(25, 30);
            this.defense = 15;
        }
    }

    @Override
    public void taunt() {
        if (isElite) {
            System.out.println(name + ": 'You won't survive this!'");
        } else {
            System.out.println(name + ": 'I'll crush you!'");
        }
    }

    @Override
    public int dropExperience() {
        return isElite ? 280 : 80;
    }

    @Override
    public int dropCoins() {
        return isElite ? 32 : 14;
    }

    // random damage instead of a fixed value
    private static int getRandomStat(int min, int max) {
        Random random = new Random();
        return random.nextInt((max - min) + 1) + min;
    }

    @Override
    public boolean isElite() {
        return this.isElite;
    }
}

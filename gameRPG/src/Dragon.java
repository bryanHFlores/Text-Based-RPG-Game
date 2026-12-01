import java.util.Random;

public class Dragon extends Enemy {
    private boolean isElite;

    // delegate to 2nd constructor
    public Dragon() {
        this(false);// default is a regular dragon
    }

    public Dragon(boolean isElite) {
        super("", 0, 0, 0);// temp

        this.isElite = isElite;

        // sets up stats
        if (isElite) {
            this.name = "Elite Dragon";
            this.hp = 400;
            this.attack = getRandomStat(40, 50);
            this.defense = 30;
        } else {
            this.name = "Dragon";
            this.hp = 200;
            this.attack = getRandomStat(30, 40);
            this.defense = 20;
        }
    }

    @Override
    public void taunt() {
        if (isElite) {
            System.out.println(name + ": 'You will not survive my flames!'");
        } else {
            System.out.println(name + ": 'Feel my flames!'");
        }
    }

    @Override
    public int dropExperience() {
        return isElite ? 1000 : 250;
    }

    @Override
    public int dropCoins() {
        return isElite ? 500 : 120;
    }

    // each dragon does random damage rather than fixed damage
    private static int getRandomStat(int min, int max) {
        Random random = new Random();
        return random.nextInt((max - min) + 1) + min;
    }

    @Override
    public boolean isElite() {
        return this.isElite;
    }
}

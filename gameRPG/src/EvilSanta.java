import java.util.Random;

/*---FIX INFINITE RESPAWNING---
 ---AFTER DYING FROM THIS BOSS ---*/
public class EvilSanta extends Enemy {
    private int playerLevel;

    public EvilSanta(Player player) {
        super("", 0, 0, 0);// temp values

        // find player level to scale the santa off the player
        int playerLevel = player.getLevel();

        // set up stats
        this.playerLevel = playerLevel;
        this.name = "Evil Santa";
        this.hp = 150 + (playerLevel * 15);
        this.attack = getRandomStat(25 + playerLevel, 40 + playerLevel);
        this.defense = 20 + (playerLevel / 2);
        // these stats all scale off player level

        // print out santa
        System.out.println("A " + name + " approaches with a wicked smile!");
        System.out
                .println("Evil Santa has: HP: " + this.hp + ", Attack: " + this.attack + ", Defense: " + this.defense);
    }

    @Override
    public void taunt() {
        System.out.println(name + ": 'I’ve come to steal your joy!'");
    }

    @Override
    public int dropExperience() {
        // exp scales off player too
        return 120 + (playerLevel * 15);
    }

    // temp
    @Override
    public int dropCoins() {
        return 20;
    }

    private static int getRandomStat(int min, int max) {
        Random random = new Random();
        return random.nextInt((max - min) + 1) + min;
    }

    @Override
    public boolean isElite() {
        return false; // No elite version for Evil Santa
    }
}

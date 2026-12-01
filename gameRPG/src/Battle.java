import java.util.Random;
import java.util.Scanner;

public class Battle {
    private Player player;
    private Enemy enemy;

    public Battle(Player player) {
        this.player = player;
    }

    // this is where the battle takes part in
    public void start() {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // declare enemy types
        Enemy[] enemies = { new Goblin(), new Dragon(), new Orc() };

        // choose what enemy they want to fight
        System.out.println("Choose an enemy to fight:");
        for (int i = 0; i < enemies.length; i++) {
            System.out.println((i + 1) + ". " + enemies[i].name + " (HP: " + enemies[i].hp + ")");
        }
        System.out.print("Enter the number of the enemy: ");
        int enemyChoice = scanner.nextInt();

        // check to see if valid input
        while (enemyChoice < 1 || enemyChoice > enemies.length) {
            System.out.print("Invalid choice. Please select a valid enemy: ");
            enemyChoice = scanner.nextInt();
        }

        // small chance for an enemy to be an elite
        boolean isElite = random.nextDouble() < 0.20;

        // create the enemy
        switch (enemyChoice) {
            case 1 -> enemy = new Goblin(isElite);
            case 2 -> enemy = new Dragon(isElite);
            case 3 -> enemy = new Orc(isElite);
        }

        System.out.println("You chose to fight the " + enemy.name + "!");

        // unique dialogue for an elite mob
        if (enemy.isElite()) {
            System.out.println("You are fighting an  " + enemy.name + "! It is much stronger then normal");
            System.out.print("Do you wish to escape? (yes/no): ");
            String escapeChoice = scanner.next();
            // escape the elite
            if (escapeChoice.equalsIgnoreCase("yes")) {
                System.out.println("You escaped the battle!");
                return;
            }
        }

        // Main combat loop
        if (player.isAlive()) {
            // as long as both are alive then the battle wont end
            while (player.isAlive() && enemy.isAlive()) {
                System.out.println("\nYour HP: " + player.hp);
                System.out.println(enemy.name + " HP: " + enemy.hp);
                System.out.println("1. Attack  2. Heal");
                System.out.print("Choose an action: ");
                int choice = scanner.nextInt();

                // this is the player attack sequence which gives a random crit chance
                if (choice == 1) {
                    boolean crit = random.nextDouble() < player.getCritChance();
                    if (crit) {
                        player.attackCrit(enemy);
                    } else {
                        player.attack(enemy);
                    }
                } else if (choice == 2) {
                    player.heal();
                }
                // this is the enemy combat
                if (enemy.isAlive()) {
                    boolean dodged = random.nextDouble() < (player.getDodgeChance() / 100);
                    if (dodged) {
                        System.out.println("you dodged the attack ogod job");
                    } else {
                        enemy.attack(player);
                    }
                } else {// enemy defeat
                    System.out.println("You defeated the " + enemy.name + "!");
                    player.gainExperience(enemy.dropExperience());
                    player.gainMoney(enemy.dropCoins());
                }
                // checks if player is alive this function is explained in character
                if (!player.isAlive()) {
                    System.out.println("You were defeated by the " + enemy.name + "...");
                    player.dead();
                }
            }
        } else {// if player dead then boss fight
            bossFight();
        }
    }

    // ultimate boss fight loop i'll probably rename it to something cooler
    public void bossFight() {
        System.out.println("\n*** You have been revived to face the ultimate challenge: Evil Santa! ***");
        enemy = new EvilSanta(player);

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        player.hp = player.getMaxHp();

        // boss battle loop if done correctly it should scale with the player
        while (!player.getPlayersLive()) {// maybe use player.isAlive()
            System.out.println("\nYour HP: " + player.hp);
            System.out.println(enemy.name + " HP: " + enemy.hp);
            System.out.println("1. Attack  2. Heal");
            System.out.print("Choose an action: ");
            int choice = scanner.nextInt();

            if (choice == 1) {
                boolean crit = random.nextDouble() < player.getCritChance();
                if (crit) {
                    player.attackCrit(enemy);
                } else {
                    player.attack(enemy);
                }
            } else if (choice == 2) {
                player.heal();
            }

            if (enemy.isAlive()) {
                boolean dodged = random.nextDouble() < (player.getDodgeChance() / 100);
                if (dodged) {
                    System.out.println("You dodged Evil Santa's attack!");
                } else {
                    enemy.attack(player);
                }
            } else {
                System.out.println("You have defeated Evil Santa and won your life back!");
                player.live();// this method brings the player back to life ultimately ending the loop
            }

            if (!player.isAlive()) {// encapsulate
                System.out.println("Evil Santa defeated you... Game Over.");
                return;// wipes the players progress completely i think
            }
        }
    }

}
/*
 * private boolean isEliteEnemy(Enemy enemy) {
 * return (enemy instanceof Goblin && ((Goblin) enemy).isElite)
 * || (enemy instanceof Dragon && ((Dragon) enemy).isElite)
 * || (enemy instanceof Orc && ((Orc) enemy).isElite);
 * }
 */

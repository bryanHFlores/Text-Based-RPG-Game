import java.util.LinkedHashMap;
import java.util.Scanner;

/*
 TODO: organize folder by implementing packages
*/
public class RPGGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // initialize variables
        System.out.print("Enter your player name: ");
        String playerName = sc.nextLine();
        Player player = new Player(playerName);

        // game loop below
        boolean gameRunning = true;

        while (gameRunning) {
            showMenu();
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    Battle battle = new Battle(player);
                    if (!player.getPlayersLive()) {// checker to see if players alive
                        System.out.println("\nYou have been defeated in battle...");
                        battle.bossFight(); // dead
                    } else {// if alive then start
                        battle.start();
                    }
                    break;
                case 2:
                    // view stats
                    showPlayerStats(player);
                    break;
                case 3:
                    // visit skill shop
                    SkillShop(player);
                    break;
                case 4:
                    showSkills(player);
                    player.viewInventory();
                    break;
                case 5:
                    // Quit the game
                    System.out.println("Thanks for playing! Goodbye.");
                    gameRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please choose again.");
            }
        }
        sc.close();
    }

    // Display the menu options
    private static void showMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Start a new battle");
        System.out.println("2. View player stats");
        System.out.println("3. Visit the shop");
        System.out.println("4. View Stat boosts");
        System.out.println("5. Quit the game");
        System.out.print("Choose an option: \n");
    }

    // display the player's stats
    private static void showPlayerStats(Player player) {
        System.out.println("\n--- Player Stats ---");
        System.out.println("Name: " + player.name);
        System.out.println("Level: " + player.getLevel());
        System.out.println("HP: " + player.hp + "/" + player.getMaxHp());
        System.out.println("Experience: " + player.getExperience() + "/" + player.getExpToLevelUp());
        System.out.println("Attack: " + player.attack);
        System.out.println("Defense: " + player.defense);
        System.out.println("Gold: " + player.getGold());
        System.out.println("Alive: " + player.getPlayersLive());
        System.out.println();
    }

    // display player skills
    private static void showSkills(Player player) {
        System.out.println("Luck " + player.getLuck() + " : Tier " + player.getLuckTier());
        System.out.println("Dodge Chance " + player.getDodgeChance() + " : Tier " + player.getDodgeTier());
        System.out.println("Crit Chance " + player.getCritChance() + " : Tier " + player.getCritTier());
        System.out.println("Attack Boost " + player.getAttackTier() * 2 + " : Tier " + player.getAttackTier());
        System.out.println("Defense Boost " + player.getDefenseTier() * 2 + " : Tier " + player.getDefenseTier());
    }

    // this function opens the player shop
    private static void SkillShop(Player player) {
        /*
         * TODO: add a skill class instead of using 2 different hashmaps
         * this will help me add more skills in the future and clean up this mess
         */
        double priceIncrease = 1.5;
        // initalize both the prices and items under 2 hashmaps
        LinkedHashMap<Integer, String> items = new LinkedHashMap<>();
        LinkedHashMap<Integer, Double> prices = new LinkedHashMap<>();

        updatePrices(player, prices, priceIncrease, items);
        Scanner sc = new Scanner(System.in);
        boolean shopping = true;

        System.out.println("\nWelcome to the Skill Shop!");

        while (shopping) {
            displayPrices(player, items, prices);
            System.out.println("Your gold: " + player.getGold());
            System.out.print("\nWhat would you like to buy? (type 'exit' to leave): ");
            String choice = sc.nextLine();

            if (choice.equalsIgnoreCase("exit")) {
                System.out.println("Going back to Menu");
                shopping = false;
            } else {
                try {
                    int skillNumber = Integer.parseInt(choice);
                    if (items.containsKey(skillNumber)) {
                        double price = prices.get(skillNumber);
                        if (player.spendGold(price)) {
                            System.out.println("You bought " + items.get(skillNumber) + " for " + price + " gold.");

                            // Upgrades player stats based on the skill purchased
                            switch (skillNumber) {
                                case 1:
                                    player.increaseLuck(5); // Increase luck by 5%
                                    System.out.println("Your luck increased by 5%!");
                                    break;
                                case 2:
                                    player.increaseDodgeChance(2.5); // Increase dodge chance by 2.5%
                                    System.out.println("Your dodge chance increased by 2.5%!");
                                    break;
                                case 3:
                                    player.increaseCritChance(5); // Increase crit chance by 5%
                                    System.out.println("Your crit chance increased by 5%!");
                                    break;
                                case 4:
                                    player.increaseAttack(2); // Increase attack by 2 points
                                    System.out.println("Your attack increased by 2!");
                                    break;
                                case 5:
                                    player.increaseDefense(2); // Increase defense by 2 points
                                    System.out.println("Your defense increased by 2!");
                                    break;
                                default:
                                    System.out.println("Invalid choice.");
                                    break;
                            }

                            // update the prices after the purchase may a better formula for this later
                            updatePrices(player, prices, priceIncrease, items);

                        } else {
                            System.out.println("You don't have enough gold to buy that item.");
                        }
                    } else {
                        System.out.println("That item is not available.");
                    }
                } catch (NumberFormatException e) {// add another catch just incase
                    System.out.println("Invalid input. Please enter a number.");
                }
            }
        }
    }

    // update the prices after each purchase
    private static void updatePrices(Player player, LinkedHashMap<Integer, Double> prices, double priceIncrease,
            LinkedHashMap<Integer, String> items) {
        prices.put(1, (double) Math.round(50 * priceIncrease * player.getLuckTier()));
        prices.put(2, (double) Math.round(10 * priceIncrease * player.getDodgeTier()));
        prices.put(3, (double) Math.round(25.0 * priceIncrease * player.getCritTier()));
        prices.put(4, (double) Math.round(20.0 * priceIncrease * player.getAttackTier()));
        prices.put(5, (double) Math.round(30.0 * priceIncrease * player.getDefenseTier()));

        // this updates the description of the price
        items.put(1, "Luck: Tier " + player.getLuckTier());
        items.put(2, "Dodge Chance: Tier " + player.getDodgeTier());
        items.put(3, "Crit Chance: Tier " + player.getCritTier());
        items.put(4, "Attack Boost: Tier " + player.getAttackTier());
        items.put(5, "Defense Boost: Tier " + player.getDefenseTier());
    }

    // display prices function to avoid repetition
    private static void displayPrices(Player player, LinkedHashMap<Integer, String> items,
            LinkedHashMap<Integer, Double> prices) {
        System.out.println("\n--- Skills Available ---:");
        for (int key : items.keySet()) {
            System.out.println(key + ". " + items.get(key) + " - " + prices.get(key) + " gold");
        }
    }
}

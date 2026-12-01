import java.util.HashMap;
import java.util.Map;

public class Player extends Character {
    private int maxHp;
    private int level;
    private int experience;
    private int expToLevelUp;
    private double dodgeChance;
    private int luck;
    private double critChance;
    private int gold;
    private int luckTier;
    private int dodgeTier;
    private int critTier;
    private int attackTier;
    private int defenseTier;
    private int attackBoost;
    private int defenseBoost;
    private boolean godMode;
    private boolean live;

    // inventory below - player defining above
    private Map<String, Integer> inventory;

    public Player(String name) {
        // initialize everything and use inheritance to get player hp, atk, def
        super(name, 100, 20, 10);
        this.maxHp = 100;
        this.level = 1;
        this.experience = 0;
        this.expToLevelUp = 100;
        this.godMode = false;
        this.gold = 500;
        this.dodgeChance = 0.0;
        this.luck = 0;
        this.critChance = 0.0;
        this.attackBoost = 0;
        this.defenseBoost = 0;
        this.luckTier = 1;
        this.dodgeTier = 1;
        this.critTier = 1;
        this.attackTier = 1;
        this.defenseTier = 1;
        this.live = true;

        this.inventory = new HashMap<>();
    }

    // add an item to your inventory
    public void addItem(String itemName, int quantity) {
        inventory.put(itemName, inventory.getOrDefault(itemName, 0) + quantity);
        System.out.println("Added " + quantity + " " + itemName + "(s) to inventory.");
    }

    // removes an item from your inventory
    public void removeItem(String itemName, int quantity) {
        if (inventory.containsKey(itemName) && inventory.get(itemName) >= quantity) {
            inventory.put(itemName, inventory.get(itemName) - quantity);
            if (inventory.get(itemName) == 0) {
                inventory.remove(itemName);
            }
            System.out.println("Removed " + quantity + " " + itemName + "(s) from inventory.");
        } else {
            System.out.println("Not enough " + itemName + " in inventory to remove.");
        }
    }

    // function to view your inventory
    public void viewInventory() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
        } else {
            System.out.println("Inventory:");
            for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }
        }
    }

    // this is the class used for healing potions
    public void heal() {
        /* TODO: add different types of healing potions */
        hp += 25;
        if (hp >= maxHp) {
            hp = maxHp; // make sure you dont heal above max
        }
        System.out.println(name + " healed for 25 HP! Current HP: " + hp);
    }

    // pickup the money from the mob you kill
    public void gainMoney(int amount) {
        this.gold += amount;
        System.out.println(name + " gained " + amount + " Gold and now has " + this.gold + " Gold");
    }

    // gain experience function
    public void gainExperience(int amount) {
        experience += amount;
        System.out.println(name + " gained " + amount + " EXP!");

        // check to see if level up
        while (experience >= expToLevelUp) {
            levelUp();
        }
    }

    // level up function
    private void levelUp() {
        level++;
        expToLevelUp += 25;
        experience = experience - expToLevelUp;// i feel like this may lead to errors
        hp += 15;
        maxHp += 15;
        hp = maxHp; // restore hp to the max every levelup
        attack += 3;
        defense += 2;
        System.out.println(name + " leveled up to level " + level + "!");
        System.out.println("New Stats - HP: " + hp + ", Attack: " + attack + ", Defense: " + defense);
    }

    // helper function to spend gold in the shop
    public boolean spendGold(double amount) {
        if (gold >= amount) {
            this.gold -= amount;
            System.out.println("You spent " + amount + " gold. Remaining gold: " + gold);
            return true;
        } else {
            System.out.println("Not enough gold!");
            return false;
        }
    }

    // heals to full hp and revives
    public void revive() {
        this.hp = getMaxHp();
    }

    // should make the player unkillable
    public void enableGodMode() {
        godMode = true;
        System.out.println(name + " has enabled God Mode!");
    }

    // disables godmode
    public void disableGodMode() {
        godMode = false;
        System.out.println(name + " has disabled God Mode!");
    }

    // flag for godmode may make an easter egg with this
    public boolean isGodMode() {
        return godMode;
    }

    // methods below are for increasing player stats
    public void increaseLuck(int amount) {
        this.luckTier += 1;
        if (this.luckTier == 10) {
            System.out.println("You're already at the limit.");
        } else {
            this.luck += amount;
            System.out.println("Luck increased by " + amount + "%. Current Luck: " + luck + "%.");
        }
    }

    public void increaseDodgeChance(double amount) {
        this.dodgeChance += amount;
        this.dodgeTier += 1;
        System.out.println("Dodge chance increased by " + amount + "%. Current Dodge Chance: " + dodgeChance + "%.");
    }

    public void increaseCritChance(double amount) {
        this.critChance += amount;
        this.critTier += 1;
        System.out.println("Crit chance increased by " + amount + "%. Current Crit Chance: " + critChance + "%.");
    }

    public void increaseAttack(int amount) {
        this.attack += amount;
        this.attackTier += 1;
        System.out.println("Attack increased by " + amount + ". Current Attack: " + attack + ".");
    }

    public void increaseDefense(int amount) {
        this.defense += amount;
        this.defenseTier += 1;
        System.out.println("Defense increased by " + amount + ". Current Defense: " + defense + ".");
    }

    public void dead() {
        live = false;
    }

    public void live() {
        live = true;
    }

    // Getters
    public int getLevel() {
        return level;
    }

    public int getExperience() {
        return experience;
    }

    public int getExpToLevelUp() {
        return expToLevelUp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getGold() {
        return gold;
    }

    public double getDodgeChance() {
        return dodgeChance;
    }

    public int getLuck() {
        return luck;
    }

    public double getCritChance() {
        return critChance;
    }

    public int getLuckTier() {
        return luckTier;
    }

    public int getDodgeTier() {
        return dodgeTier;
    }

    public int getCritTier() {
        return critTier;
    }

    public int getAttackTier() {
        return attackTier;
    }

    public int getDefenseTier() {
        return defenseTier;
    }

    public int getAttackBoost() {
        return attackBoost;
    }

    public int getDefenseBoost() {
        return defenseBoost;
    }

    public boolean getPlayersLive() {
        return live;
    }
}

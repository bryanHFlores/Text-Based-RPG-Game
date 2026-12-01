public class Armor {
    private String name;
    private int defenseBoost;
    private String body_part;

    /*
     * TODO: implement polymorphism and abstract functions
     * to make a variety of armor types from different mobs
     */
    public Armor(String name, int defenseBoost, String body_part) {
        this.name = name;
        this.defenseBoost = defenseBoost;
        this.body_part = body_part;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getDefenseBoost() {
        return defenseBoost;
    }

    public String getType() {
        return body_part;
    }

    // toString to print armor details
    @Override
    public String toString() {
        return name + " (Defense: " + defenseBoost + ")";
    }
}

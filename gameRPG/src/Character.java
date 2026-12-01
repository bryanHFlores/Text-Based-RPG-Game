public class Character {
    protected String name;
    protected int hp;
    protected int attack;
    protected int defense;

    public Character(String name, int hp, int attack, int defense) {// inheritance for all entities
        this.name = name;
        this.hp = hp;
        this.attack = attack;
        this.defense = defense;
    }
    // this class uses polymorphism to avoid a ton of repetition that i used in my
    // first game

    /*
     * this function acts as a quick checker during combat to find if the players
     * still alive
     * this remoes a lot of repetition
     */
    public boolean isAlive() {
        return hp > 0;
    }

    // take damage calculations here for all entities
    public void takeDamage(int damage) {
        int damageTaken = Math.max(0, damage - defense);
        hp -= damageTaken;
        System.out.println(name + " took " + damageTaken + " damage! Remaining HP: " + hp);
    }

    // attack calculation for all entities
    public void attack(Character target) {
        System.out.println("-------" + name + " attacks " + target.name + "!-------");
        target.takeDamage(attack);
    }

    // crit chance for all entities
    public void attackCrit(Character target) {
        System.out.println("-------" + name + " attacks " + target.name + " and hit a critical!-------");
        target.takeDamage(attack * 2);
    }
}

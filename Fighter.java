public class Fighter {
    private String name;
    private int hp;
    private int attackPower;

    /**
     * Creates a new Fighter with given stats.
     * @param name the fighter's name
     * @param hp starting health points
     * @param attackPower base attack strength
     */
    public Fighter(String name, int hp, int attackPower) {
        this.name = name;
        this.hp = hp;
        this.attackPower = attackPower;
    }

    /** @return the fighter's name */
    public String getName() { return name; }

    /** @return current hp */
    public int getHp() { return hp; }

    /** @return attack power */
    public int getAttackPower() { return attackPower; }

    /** @param hp set new hp */
    public void setHp(int hp) { this.hp = hp; }

    /** @param attackPower set new attack power */
    public void setAttackPower(int attackPower) { this.attackPower = attackPower; }

    /**
     * Reduces hp when fighter takes damage.
     * @param damage amount to subtract
     */
    public void takeDamage(int damage) {
        hp -= damage;
        if (hp < 0) hp = 0;
    }

    /**
     * Checks if fighter is still alive.
     * @return true if hp > 0
     */
    public boolean isAlive() {
        return hp > 0;
    }
}

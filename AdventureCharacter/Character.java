package AdventureCharacter;

public class Character {
    public int maxHealth;
    public int currentHealth;
    public String name;

    public Character(String name, int maxHealth) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
    }

    @Override
    public String toString() {
        if (maxHealth <= 0) {
            return String.format("%s : KO", name);
        }
        return String.format("%s : %d/%d", name, currentHealth, maxHealth);
    }

    public void takeDamage(int dmg) {
        currentHealth -= dmg;
        if (currentHealth < 0) currentHealth = 0;
    }

    public void attack(Character tgt) {
        tgt.takeDamage(9);
    }
}

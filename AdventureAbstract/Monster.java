package AdventureAbstract;

public class Monster extends Character{
    public Monster(String name, int maxHealth) {
        super(name, maxHealth);
    }

    @Override
    public String toString() {
        if (currentHealth <= 0) {
            return String.format("%s is a monster and is dead", name);
        }
        return String.format("%s is a monster with %d HP", name, currentHealth);
    }

    public void takeDamage(int dmg) {
        currentHealth -= dmg*0.8;
        if (currentHealth < 0) currentHealth = 0;
    }

    public void attack(Character tgt) {
        if (this.currentHealth == 0) return;
        tgt.takeDamage(7);
    }
}

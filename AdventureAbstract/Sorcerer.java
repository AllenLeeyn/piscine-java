package AdventureAbstract;

public class Sorcerer extends Character implements Healer {
    public int healCapacity;

    public Sorcerer(String name, int maxHealth, int healCapacity) {
        super(name, maxHealth);
        this.healCapacity = healCapacity;
    }

    public int getHealCapacity() {
        return healCapacity;
    }

    public void heal(Character tgt) {
        tgt.currentHealth += healCapacity;
        if (tgt.currentHealth > tgt.maxHealth) 
            tgt.currentHealth = tgt.maxHealth;
    }

    @Override
    public String toString() {
        if (currentHealth <= 0) {
            return String.format("%s is a dead sorcerer. So bad, it could heal %d HP.", name, healCapacity);
        }
        return String.format("%s is a sorcerer with %d HP. It can heal %d HP.", name, currentHealth, healCapacity);
    }

    public void takeDamage(int dmg) {
        currentHealth -= dmg;
        if (currentHealth < 0) currentHealth = 0;
    }

    public void attack(Character tgt) {
        this.heal(this);
        if (this.currentHealth == 0) return;
        tgt.takeDamage(10);
    }
}

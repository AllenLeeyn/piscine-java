package AdventureAbstract;

public class Templar extends Character implements Healer, Tank {
    private final int healCapacity;
    private final int shield;
    
    public Templar(String name, int maxHealth, int healCapacity, int shield) {
        super(name, maxHealth);
        this.healCapacity = healCapacity;
        this.shield = shield;
    }

    public int getHealCapacity() {
        return healCapacity;
    }

    public void heal(Character tgt) {
        tgt.currentHealth += healCapacity;
        if (tgt.currentHealth > tgt.maxHealth) 
            tgt.currentHealth = tgt.maxHealth;
    }

    public int getShield() {
        return shield; 
    }
    
    @Override
    public String toString() {
        if (currentHealth <= 0) {
            return String.format("%s has been beaten, even with its %d shield. So bad, it could heal %d HP.",
                name, shield, healCapacity);
        }
        return String.format("%s is a strong Templar with %d HP. It can heal %d HP and has a shield of %d.",
            name, currentHealth, healCapacity, shield);
    }

    public void takeDamage(int dmg) {
        int finalDmg = dmg-shield;
        if (finalDmg <= 0) return;
        currentHealth -= finalDmg;
        if (currentHealth < 0) currentHealth = 0;
    }

    public void attack(Character tgt) {
        this.heal(this);
        if (this.currentHealth == 0) return;
        tgt.takeDamage(6);
    }
}

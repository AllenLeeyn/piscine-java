public class Sorcerer extends Character implements Healer {
    private final int healCapacity;

    public Sorcerer(String name, int maxHealth, int healCapacity) {
        super(name, maxHealth);
        this.healCapacity = healCapacity;
    }

    public int getHealCapacity() {
        return healCapacity;
    }

    public void heal(Character tgt) {
        tgt.currentHealth += healCapacity;
        if (tgt.currentHealth > tgt.getMaxHealth()) 
            tgt.currentHealth = tgt.getMaxHealth();
    }

    @Override
    public String toString() {
        if (currentHealth <= 0) {
            return String.format("%s is a dead sorcerer. So bad, it could heal %d HP.",
                getName(), getHealCapacity());
        }
        return String.format("%s is a sorcerer with %d HP. It can heal %d HP.", getName(),
            getCurrentHealth(), getHealCapacity());
    }
}

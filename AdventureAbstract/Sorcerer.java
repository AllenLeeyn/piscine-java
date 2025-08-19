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
        tgt.setCurrentHealth(tgt.getCurrentHealth() + healCapacity);
        if (tgt.getCurrentHealth() > tgt.getMaxHealth()) 
            tgt.setCurrentHealth(tgt.getMaxHealth());
    }

    @Override
    public String toString() {
        if (getCurrentHealth() <= 0) {
            return String.format("%s is a dead sorcerer. So bad, it could heal %d HP.",
                getName(), getHealCapacity());
        }
        return String.format("%s is a sorcerer with %d HP. It can heal %d HP.", getName(),
            getCurrentHealth(), getHealCapacity());
    }

    public void takeDamage(int dmg) {
        setCurrentHealth(getCurrentHealth() - dmg);
        if (getCurrentHealth() < 0) setCurrentHealth(0);
    }

    public void attack(Character tgt) {
        this.heal(this);
        if (getCurrentHealth() == 0) return;
        tgt.takeDamage(10);
    }
}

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
        tgt.setCurrentHealth(tgt.getCurrentHealth() + healCapacity);
        if (tgt.getCurrentHealth() > tgt.getMaxHealth()) 
            tgt.setCurrentHealth(tgt.getMaxHealth());
    }

    public int getShield() {
        return shield; 
    }
    
    @Override
    public String toString() {
        if (getCurrentHealth() <= 0) {
            return String.format("%s has been beaten, even with its %d shield. So bad, it could heal %d HP.",
                getName(), getShield(), getHealCapacity());
        }
        return String.format("%s is a strong Templar with %d HP. It can heal %d HP and has a shield of %d.",
            getName(), getCurrentHealth(), getHealCapacity(), getShield());
    }

    public void takeDamage(int dmg) {
        int finalDmg = dmg-shield;
        if (finalDmg <= 0) return;
        setCurrentHealth(getCurrentHealth() - finalDmg);
        if (getCurrentHealth() < 0) setCurrentHealth(0);
    }

    public void attack(Character tgt) {
        this.heal(this);
        if (getCurrentHealth() == 0) return;
        tgt.takeDamage(6);
    }
}

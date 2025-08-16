package AdventureCatch;

public class Templar extends Character implements Healer, Tank {
    private final int healCapacity;
    private final int shield;
    
    public Templar(String name, int maxHealth, int healCapacity, int shield, Weapon weapon) {
        super(name, maxHealth, weapon);
        this.healCapacity = healCapacity;
        this.shield = shield;
    }

    public int getHealCapacity() {
        return healCapacity;
    }

    public void heal(Character tgt) throws DeadCharacterException {
        if (this.currentHealth == 0) throw new DeadCharacterException(this);
        if (tgt.currentHealth == 0) throw new DeadCharacterException(tgt);

        tgt.currentHealth += healCapacity;
        if (tgt.currentHealth > tgt.maxHealth) 
            tgt.currentHealth = tgt.maxHealth;
    }

    public int getShield() {
        return shield; 
    }
    
    @Override
    public String toString() {
        String res = "";
        if (currentHealth <= 0) {
            res = String.format("%s has been beaten, even with its %d shield. So bad, it could heal %d HP.",
                name, shield, healCapacity);
        } else {
            res = String.format("%s is a strong Templar with %d HP. It can heal %d HP and has a shield of %d.",
                name, currentHealth, healCapacity, shield);
        }
        if (weapon != null) {
            res += " He has the weapon " + weapon.toString();
        }
        return res;
    }

    public void takeDamage(int dmg) throws DeadCharacterException{
        if (this.currentHealth == 0) throw new DeadCharacterException(this);

        int finalDmg = dmg-shield;
        if (finalDmg <= 0) return;
        currentHealth -= finalDmg;
        if (currentHealth < 0) currentHealth = 0;
    }

    public void attack(Character tgt) throws DeadCharacterException{
        if (this.currentHealth == 0) throw new DeadCharacterException(this);
        
        this.heal(this);
        int dmg = 6;
        if (this.weapon != null) {
            dmg = weapon.getDamage();
        }
        if (this.currentHealth == 0) return;
        tgt.takeDamage(dmg);
    }
}

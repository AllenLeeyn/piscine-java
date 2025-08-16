package AdventureCatch;

public class Sorcerer extends Character implements Healer {
    public int healCapacity;

    public Sorcerer(String name, int maxHealth, int healCapacity, Weapon weapon) {
        super(name, maxHealth, weapon);
        this.healCapacity = healCapacity;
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

    @Override
    public String toString() {
        String res = "";
        if (currentHealth <= 0) {
            res = String.format("%s is a dead sorcerer. So bad, it could heal %d HP.", name, healCapacity);
        } else {
            res = String.format("%s is a sorcerer with %d HP. It can heal %d HP.", name, currentHealth, healCapacity);
        }
        if (weapon != null) {
            res += " He has the weapon " + weapon.toString();
        }
        return res;
    }

    public void takeDamage(int dmg) throws DeadCharacterException{
        if (this.currentHealth == 0) throw new DeadCharacterException(this);
        currentHealth -= dmg;
        if (currentHealth < 0) currentHealth = 0;
    }

    public void attack(Character tgt) throws DeadCharacterException{
        if (this.currentHealth == 0) throw new DeadCharacterException(this);
        
        this.heal(this);
        int dmg = 10;
        if (this.weapon != null) {
            dmg = weapon.getDamage();
        }
        if (this.currentHealth == 0) return;
        tgt.takeDamage(dmg);
    }
}

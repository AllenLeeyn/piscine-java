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
        if (this.getCurrentHealth() == 0) throw new DeadCharacterException(this);
        if (tgt.getCurrentHealth() == 0) throw new DeadCharacterException(tgt);

        tgt.setCurrentHealth(tgt.getCurrentHealth() + healCapacity);
        if (tgt.getCurrentHealth() > tgt.getMaxHealth()) 
            tgt.setCurrentHealth(tgt.getMaxHealth());
    }

    public int getShield() {
        return shield; 
    }
    
    @Override
    public String toString() {
        String res = "";
        if (getCurrentHealth() <= 0) {
            res = String.format("%s has been beaten, even with its %d shield. So bad, it could heal %d HP.",
                getName(), getShield(), getHealCapacity());
        } else {
            res = String.format("%s is a strong Templar with %d HP. It can heal %d HP and has a shield of %d.",
                getName(), getCurrentHealth(), getHealCapacity(), getShield());
        }
        if (getWeapon() != null) {
            res += " He has the weapon " + getWeapon().toString();
        }
        return res;
    }

    public void takeDamage(int dmg) throws DeadCharacterException{
        if (getCurrentHealth() == 0) throw new DeadCharacterException(this);

        int finalDmg = dmg-shield;
        if (finalDmg <= 0) return;
        setCurrentHealth(getCurrentHealth() - finalDmg);
        if (getCurrentHealth() < 0) setCurrentHealth(0);
    }

    public void attack(Character tgt) throws DeadCharacterException{
        if (getCurrentHealth() == 0) throw new DeadCharacterException(this);
        
        this.heal(this);
        int dmg = 6;
        if (getWeapon() != null) {
            dmg = getWeapon().getDamage();
        }
        if (getCurrentHealth() == 0) return;
        tgt.takeDamage(dmg);
    }
}

public class Sorcerer extends Character implements Healer {
    private final int healCapacity;

    public Sorcerer(String name, int maxHealth, int healCapacity, Weapon weapon) {
        super(name, maxHealth, weapon);
        this.healCapacity = healCapacity;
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

    @Override
    public String toString() {
        String res = "";
        if (getCurrentHealth() <= 0) {
            res = String.format("%s is a dead sorcerer. So bad, it could heal %d HP.",
                getName(), getHealCapacity());
        } else {
            res = String.format("%s is a sorcerer with %d HP. It can heal %d HP.",
                getName(), getCurrentHealth(), getHealCapacity());
        }
        if (getWeapon() != null) {
            res += " He has the weapon " + getWeapon().toString();
        }
        return res;
    }

    public void takeDamage(int dmg) throws DeadCharacterException{
        if (getCurrentHealth() == 0) throw new DeadCharacterException(this);

        setCurrentHealth(getCurrentHealth() - dmg);
        if (getCurrentHealth() < 0) setCurrentHealth(0);
    }

    public void attack(Character tgt) throws DeadCharacterException{
        if (getCurrentHealth() == 0) throw new DeadCharacterException(this);

        this.heal(this);
        int dmg = 10;
        if (getWeapon()!= null) {
            dmg = getWeapon().getDamage();
        }
        if (getCurrentHealth() == 0) return;
        tgt.takeDamage(dmg);
    }
}

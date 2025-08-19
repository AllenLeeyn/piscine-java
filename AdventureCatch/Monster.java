public class Monster extends Character{
    public Monster(String name, int maxHealth, Weapon weapon) {
        super(name, maxHealth, weapon);
    }

    @Override
    public String toString() {
        String res = "";
        if (getCurrentHealth() <= 0) {
            res = String.format("%s is a monster and is dead.", getName());
        } else {
            res = String.format("%s is a monster with %d HP.",
                getName(), getCurrentHealth());
        }
        if (getWeapon() != null) {
            res += " He has the weapon " + getWeapon().toString();
        }
        return res;
    }

    public void takeDamage(int dmg) throws DeadCharacterException{
        if (getCurrentHealth() == 0) throw new DeadCharacterException(this);
        
        setCurrentHealth(getCurrentHealth() - (int)(dmg*0.8));
        if (getCurrentHealth() < 0) setCurrentHealth(0);
    }

    public void attack(Character tgt) throws DeadCharacterException{
        if (getCurrentHealth() == 0) throw new DeadCharacterException(this);

        int dmg = 7;
        if (getWeapon() != null) {
            dmg = getWeapon().getDamage();
        }
        if (getCurrentHealth() == 0) return;
        tgt.takeDamage(dmg);
    }
}

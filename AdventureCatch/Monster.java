package AdventureCatch;

public class Monster extends Character{
    public Monster(String name, int maxHealth, Weapon weapon) {
        super(name, maxHealth, weapon);
    }

    @Override
    public String toString() {
        String res = "";
        if (currentHealth <= 0) {
            res = String.format("%s is a monster and is dead.", name);
        } else {
            res = String.format("%s is a monster with %d HP.", name, currentHealth);
        }
        if (weapon != null) {
            res += " He has the weapon " + weapon.toString();
        }
        return res;
    }

    public void takeDamage(int dmg) throws DeadCharacterException{
        if (this.currentHealth == 0) throw new DeadCharacterException(this);
        
        currentHealth -= dmg*0.8;
        if (currentHealth < 0) currentHealth = 0;
    }

    public void attack(Character tgt) throws DeadCharacterException{
        if (this.currentHealth == 0) throw new DeadCharacterException(this);

        int dmg = 7;
        if (this.weapon != null) {
            dmg = weapon.getDamage();
        }
        if (this.currentHealth == 0) return;
        tgt.takeDamage(dmg);
    }
}

public class Monster extends Character{
    public Monster(String name, int maxHealth) {
        super(name, maxHealth);
    }

    @Override
    public String toString() {
        if (getCurrentHealth() <= 0) {
            return String.format("%s is a monster and is dead", getName());
        }
        return String.format("%s is a monster with %d HP", getName(), getCurrentHealth());
    }

    public void takeDamage(int dmg) {
        setCurrentHealth(getCurrentHealth() - (int)(dmg*0.8));
        if (getCurrentHealth() < 0) setCurrentHealth(0);
    }

    public void attack(Character tgt) {
        if (getCurrentHealth() == 0) return;
        tgt.takeDamage(7);
    }
}

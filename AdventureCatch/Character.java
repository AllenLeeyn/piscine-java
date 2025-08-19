import java.util.ArrayList;
import java.util.List;

public abstract class Character {
    private static List<Character> allCharacters = new ArrayList<>();
    private final int maxHealth;
    private int currentHealth;
    private final String name;
    private Weapon weapon;

    public Character(String name, int maxHealth, Weapon weapon) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
        this.weapon = weapon;

        allCharacters.add(this);
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getCurrentHealth() {
        return currentHealth;
    }

    protected void setCurrentHealth(int newCurrentHealth) {
        currentHealth = newCurrentHealth;
    }

    public String getName() {
        return name;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    @Override
    public String toString() {
        if (currentHealth <= 0) {
            return String.format("%s : KO", name);
        }
        return String.format("%s : %d/%d", name, currentHealth, maxHealth);
    }

    public abstract void takeDamage(int dmg) throws DeadCharacterException;

    public abstract void attack(Character tgt) throws DeadCharacterException;

    public static String printStatus() {
        String result = "";
        if (allCharacters.size() == 0) {
            result += "Nobody's fighting right now !\n";
        } else {
            result += "Characters currently fighting :\n";
            for (Character c: allCharacters) {
            result += " - " + c.toString() + "\n";
            }
        }
        return String.format("""
            ------------------------------------------
            %s------------------------------------------
            """, result);
    }

    public static Character fight(Character c1, Character c2) {
        try {
            while (true) {
                c1.attack(c2);
                c2.attack(c1);
            }
        } catch (DeadCharacterException e) {
            if (c1.getCurrentHealth() > 0) {
                return c1;
            } else {
                return c2;
            }
        }
    }
}

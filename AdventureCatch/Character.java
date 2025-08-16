package AdventureCatch;

import java.util.ArrayList;
import java.util.List;

public abstract class Character {
    public static List<Character> allCharacters = new ArrayList<>();
    public int maxHealth;
    public int currentHealth;
    public String name;
    public Weapon weapon;

    public Character(String name, int maxHealth, Weapon weapon) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
        this.weapon = weapon;

        allCharacters.add(this);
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
        String result = separatorLine() + "\n";
        if (allCharacters.size() == 0) {
            result += "Nobody's fighting right now !\n";
        } else {
            result += "Characters currently fighting : \n";
            for (Character c: allCharacters) {
            result += " - " + c.toString() + "\n";
            }
        }

        result += separatorLine();
        return result;
    }

    static String separatorLine() {
        return "------------------------------------------";
    }

    public static Character fight(Character c1, Character c2)  throws DeadCharacterException{
        while (c1.currentHealth > 0 && c2.currentHealth > 0) {
            c1.attack(c2);
            c2.attack(c1);
        }
        if (c1.currentHealth == 0) {
            return c2;
        }
        return c1;
    }
}

package AdventureInterface;

import java.util.ArrayList;
import java.util.List;

public class Character {
    public static List<Character> allCharacters = new ArrayList<>();
    public int maxHealth;
    public int currentHealth;
    public String name;

    public Character(String name, int maxHealth) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;

        allCharacters.add(this);
    }

    @Override
    public String toString() {
        if (currentHealth <= 0) {
            return String.format("%s : KO", name);
        }
        return String.format("%s : %d/%d", name, currentHealth, maxHealth);
    }

    public void takeDamage(int dmg) {
        currentHealth -= dmg;
        if (currentHealth < 0) currentHealth = 0;
    }

    public void attack(Character tgt) {
        if (this.currentHealth == 0) return;
        tgt.takeDamage(9);
    }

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

    public static Character fight(Character c1, Character c2) {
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

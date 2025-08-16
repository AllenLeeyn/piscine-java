package AdventureException;

public class DeadCharacterException extends Exception{
    private Character c;
    public DeadCharacterException(Character c) {
        this.c = c;
    }

    public String getMessage() {
        if (c instanceof Sorcerer) {
            return String.format("The sorcerer %s is dead.", c.name);
        } else 
        if (c instanceof Templar) {
            return String.format("The templar %s is dead.", c.name);
        }
        return String.format("The monster %s is dead.", c.name);
    }
}

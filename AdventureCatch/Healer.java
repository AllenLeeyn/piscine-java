package AdventureCatch;

public interface Healer {
    void heal(Character tgt) throws DeadCharacterException;
    int getHealCapacity();
}

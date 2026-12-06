package model;

public class SnailFood extends Food {
    public SnailFood() { super("Snail Food", 10); }

    @Override
    public void applyEffect(Pet pet) { pet.changeHunger(20); }
}
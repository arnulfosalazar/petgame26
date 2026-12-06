package model;

public class KelpTreat extends Food {
    public KelpTreat() { super("Kelp Treat", 20); }

    @Override
    public void applyEffect(Pet pet) {
        pet.changeHunger(10);
        pet.changeHappiness(10);
    }
}
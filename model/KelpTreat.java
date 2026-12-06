package model;

class kelpTreat extends Food{
    public kelpTreat(String name,int price){
        super("Kelp Treat",20);
    }
    @Override
    public void applyEffect(Pet pet){
        pet.changeHunger(10);
        pet.changeHappiness(10);
    }
}
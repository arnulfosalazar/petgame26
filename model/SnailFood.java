package model;

class SnailFood extends Food {
    public SnailFood(String name,int price){
        super("Snail Food",10);
    }
    @Override 
    public void applyEffect(Pet pet){
        pet.changeHunger(20);
    }
}
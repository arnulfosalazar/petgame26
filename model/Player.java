package model;

public class Player {
    private int coins;

    public Player() { coins = GameConfig.STARTING_COINS; }

    public int getCoins() { return coins; }

    //Works with any food: poly
    public boolean feed(Pet pet, Food food) {
        if (coins < food.getPrice()) return false;   //Can't afford it
        coins -= food.getPrice();
        food.applyEffect(pet);
        return true;
    }
}
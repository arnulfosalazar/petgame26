package model;

public class Player{
    //money for upgrades or rankings
    private int coins;

    public Player(){
        // starting with 100 coins would prop be best?
        coins=100;
    }
    public int getCoins(){
        return coins; 
    }
}
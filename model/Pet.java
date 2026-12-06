package model;

public abstract class Pet {

    public static final int MAX_STAT = 100; //STATIC constant
    private static int petCount = 0;

    private String name;
 
    private int hunger, happiness, stamina, clean; //Stats
    
    public Pet(String name){
        this.name = name;
        hunger = happiness = stamina = clean = MAX_STAT; //Setting max
        petCount++;
    }
    //the getters
    public String getName(){
        return name;
    }
    public int getHunger(){
        return hunger;
    }
    public int getHappiness(){
        return happiness;
    }
    public int getStamina(){
        return stamina;
    }
    public int getClean(){
        return clean;

    }
    public int getHp(){
        return hp;
    }
    // done to avoid hunger going above 100 or below 0
    // will chagne hunger depending on the food
    //thinking of doing composition by puting this in food to change hunger 
    // and maybe hapiness depending on the food
    public void changeHunger(int amount){
        hunger+=amount;
        if(hunger>100) {
            hunger=100;
        } else if(hunger<0) {
            hunger=0;
        }
    }
        // done to avoid happiness going above 100 or below 0
     public void changeHappiness(int amount){
        happiness+=amount;
        if(happiness>100) {
            happiness=100;
        } else if(happiness<0) {
            happiness=0;
        }
    }



}
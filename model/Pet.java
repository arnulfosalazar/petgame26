package model;

public abstract class Pet{
    //gary
    private String name;
    //see if gary is hungry or not 
    private int hunger;
    //1-100 how happy is gary
    private int happiness;
    //is gary too tired to do anything 
    private int stamina;
    //how dirty is gary
    private int clean;
    //garys health
    private int hp;
    
    public Pet(String name){
        this.name=name;
        hunger=100;
        happiness=100;
        stamina=100;
        clean=100;
        hp=100;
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
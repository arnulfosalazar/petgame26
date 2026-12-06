//this is for the different foods gary can eat
public abstract class Food{

private String name;
private int price; 

public Food(String name,int price){
    this.name=name;
    this.price = price;
}
//for da food name
public String getName(){
    return name;
}
//for da food price
public int getPrice(){
    return price;
}

public abstract void applyEffect(Pet pet); // will basically feed gary
// also raise happniess depening on what food is given
// name is place holder in case someone thinks of a better one
}

// for the different food gary can eat
// each one got different name and price
//maybe add happiness to one?
class snailFood extends Food{
    public snailFood(String name,int price){
        super("Snail Food",10);
    }
    @Override 
    public void applyEffect(Pet pet){
        pet.changeHunger(20);
    }
}
// thinking of making this give more happiness but less hunger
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
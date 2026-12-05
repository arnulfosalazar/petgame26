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



}

// for the different food gary can eat
// each one got different name and price
//maybe add happiness to one?
class snailFood extends Food{
    public snailFood(String name,int price){
        super("Snail Food",15);
    }
}

class kelpTreat extends Food{
    public kelpTreat(String name,int price){
        super("Kelp Treat",20);
    }
}
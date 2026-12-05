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
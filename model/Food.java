//this is for the different foods gary can eat
package model;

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
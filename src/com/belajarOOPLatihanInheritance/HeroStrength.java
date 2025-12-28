package com.belajarOOPLatihanInheritance;

public class HeroStrength extends Hero{
    String type = "Strength";


    // subclass constructor
    HeroStrength(String nameInput, double attackPowerInput, double healthInput) {
        super(nameInput, attackPowerInput, healthInput);
    }

    @Override
    void display() {
        super.display();
        System.out.println("Type: " + this.type);
    }

    // //method
    // void display() {
    //     super.display();
    //     System.out.println("Type: Strength");
    // }

    @Override
    void takeDamage(double damage) {
        System.out.println(this.name + " receive half damage " + damage + "->" + 0.5*damage);
        this.health -= 0.5*damage;        
    }
}

package com.belajarOOPLatihanInheritance;

public class Hero {
    //attribut
    String name;
    double attackPower, health;

    //constructor
    Hero(String nameInput, double attackPowerInput, double healthInput) {
        this.name = nameInput;
        this.attackPower = attackPowerInput;
        this.health = healthInput;
    }

    //method attack
    void attack(Hero enemy) {
        System.out.println("\n" + this.name + " attack " + enemy.name );
        enemy.takeDamage(this.attackPower);
    }

    void takeDamage(double damage) {
        this.health -= damage;
        System.out.println(this.name + " receive damage " + damage);
        // System.out.println(this.name + " health now " + this.health);
    }


    void display() {
        System.out.println("\nName: " + this.name);
        System.out.println("Health: " + this.health);        
        System.out.println("Attack Power: " + this.attackPower);
    }
}
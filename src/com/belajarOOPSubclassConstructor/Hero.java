package com.belajarOOPSubclassConstructor;

public class Hero {
    //atribut
    String name;
    double DefencePower;

    //constriuctor
    Hero(String name, double DefencePower){
        this.name = name;
        this.DefencePower = DefencePower;
    }

    Hero(String name){
        this.name = name;
    }

    //method
    void display(){
        System.out.println("Nama Hero: " + this.name);
    }
}

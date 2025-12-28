package com.belajarOOPSubclassConstructor;

public class HeroStrength extends Hero{
    // //atribut
    // int power;

    // //constructor
    // HeroStrength(String name, int power){
    //     super(name); //memanggil constructor dari superclass (Hero)
    //     this.power = power;
    // }

    // //method
    // void display(){
    //     super.display(); //memanggil method display dari superclass (Hero)
    //     System.out.println("Power: " + this.power);
    // }


    HeroStrength (String name, double DefencePower){
        super(name, DefencePower); //memanggil constructor dari superclass (Hero)
    }

    HeroStrength (String name){
        super(name); //memanggil constructor dari superclass (Hero)
    }
}

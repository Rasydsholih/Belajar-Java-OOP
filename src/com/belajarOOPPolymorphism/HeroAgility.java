package com.belajarOOPPolymorphism;

public class HeroAgility extends Hero {
    String type = "Agility";

    HeroAgility(String nama) {
        super(nama);
    }

    @Override
    void display() {
        super.display();
        System.out.println("Type: \t" + this.type);

    }

    void showoff() {
        System.out.println("Hero Agility " + this.nama + " is showing off");
    }
    
}

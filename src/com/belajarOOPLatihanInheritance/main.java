package com.belajarOOPLatihanInheritance;




public class main {
    public static void main(String[] args) {
        Hero hero1 = new Hero("Alucard", 100, 1000);
        hero1.display();

        HeroStrength hero2 = new HeroStrength("Zilong", 90, 900);
        hero2.display();
        

        hero1.attack(hero2);
        hero2.attack(hero1);

        hero1.display();
        hero2.display();

    }
}

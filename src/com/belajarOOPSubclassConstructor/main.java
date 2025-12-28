package com.belajarOOPSubclassConstructor;



// subclasss




public class main {
    public static void main(String[] args) {
        Hero hero1 = new Hero("sniper", 10);// ini pake constructor super class
        hero1.display();

        HeroStrength hero2 = new HeroStrength("Axe", 10);
        hero2.display();

        HeroStrength hero3 = new HeroStrength("Sven");
        hero3.display();
    }
}


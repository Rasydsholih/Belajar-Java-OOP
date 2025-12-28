package com.belajarOOPPolymorphism;

public class Main {

    public static void main(String[] args) {
      Hero hero1 = new Hero("Ucup");
      HeroStrength hero2 = new HeroStrength("Otong");
      hero1.display();
      hero2.display();

      // polymorphic
      Hero hero3 = new HeroAgility("Maria");
      hero3.display();

      HeroAgility hero4 = new HeroAgility("Mahmud");
      hero4.display();
      hero4.showoff();
      //tidak bisa 
      //Herointel hero4  = new Herointel("Mahmud");
      //hero4.display();

      //arrat list
      Hero[] kumpulanHero = new Hero[4];
      kumpulanHero[0] = 
      kumpulanHero[1] = hero2;
      kumpulanHero[2] = hero3;
      kumpulanHero[3] = hero4;//casting

      kumpulanHero[0].display();
      kumpulanHero[1].display();
      kumpulanHero[2].display();

      //method calss
      //   kumpulanHero[3].showoff();//tidak bisa
      hero4.showoff();

      //aplikasi
      hero1.attack(hero2);
      hero2.attack(hero1);
      hero3.attack(hero1);
      hero4.attack(hero2);
      
    }
    
}

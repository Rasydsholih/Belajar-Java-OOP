package com.belajarOOPAbstractClass.tutorial;

// import com.hero.Hero;

import com.belajarOOPAbstractClass.hero.HeroAgility;
import com.belajarOOPAbstractClass.hero.HeroIntel;


public class Main {
	
	public static void main(String[] args) {
		
		// membuat object dari kelas non-abstract
		HeroIntel hero1 = new HeroIntel("Otong");
		hero1.display();

		HeroAgility hero2= new HeroAgility("Mario");
		hero2.display();

		// membuat object dari kelas abstract
		// Hero hero3 = new Hero("Mario");
		// hero3.display();
	}
}

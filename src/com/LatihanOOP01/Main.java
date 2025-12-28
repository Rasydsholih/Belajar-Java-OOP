package com.LatihanOOP01;


//player
class Player{
    String nama;
    double health;
    int level;
    //object member
    Weapon weapon;
    Armor armor;

    //constructor
    Player(String nama, double health){
        this.nama = nama;
        this.health = health;
  
    }

    void attack(Player opponent){
        double attackPower = this.weapon.attackPower;
        System.out.println(this.nama + " attacks " + opponent.nama + " with power: " + attackPower);
        opponent.defence(attackPower);
    }

    void defence(double attackPower){
        //akan mengambil nilai defence dari armor
        //jika attack power lebih > armor defence maka damage 

        double damage;
        if(this.armor.defencePower < attackPower){
            damage = attackPower - this.armor.defencePower;
        } else {
            damage = 0;
        }

        this.health -= damage;
        System.out.println(this.nama + " gets damage: " + damage);
    }

    void equipWeapon(Weapon weapon) {
        this.weapon = weapon;
        
    }

    void equipArmor(Armor armor) {
        this.armor = armor;
    }

    void display() {
        System.out.println("\nName: " + this.nama);
        System.out.println("Health: " + this.health + "hp");
        this.weapon.display();
        this.armor.display();
    }

}

//senjata
class Weapon{
    double attackPower;
    String nama;

    Weapon(String nama, double attackPower) {
        this.nama = nama;
        this.attackPower = attackPower;
    }

    void display(){
        System.out.println("Weapon Name: " + this.nama + ", Attack Power: " + this.attackPower);
    }
}

//armor
class Armor{
    double defencePower;
    String nama;

    Armor(String nama,double defencePower) {
        this.nama = nama;
        this.defencePower = defencePower;
    }

    void display(){
        System.out.println("Armor Name: " + this.nama + ", Defence Power: " + this.defencePower);
    }
}


public class Main {
    public static void main(String[] args) {
        //membuat objek player
        Player player1 = new Player("opor", 100);
        Player player2 = new Player("soto", 50);

        //membuat objek weapon
        Weapon pedang = new Weapon("pedang",15);
        Weapon kapak = new Weapon("kapak",100);


        //membuat objek armor
        Armor bajuBesi = new Armor("baju besi",15);
        Armor rompiParkir = new Armor("Rompi Parkir",0);


        //equip weapon dan armor ke player1
        player1.equipWeapon(pedang);
        player1.equipArmor(bajuBesi);
        player1.display();


        //equip weapon dan armor ke player2
        player2.equipWeapon(kapak);
        player2.equipArmor(rompiParkir);
        player2.display();


        //pertempuran
        System.out.println("\nPertempuran dimulai!");
        System.out.println("\n episode 1 \n");
        player1.attack(player2);
        player1.display();
        player2.display();
        System.out.println("\n episode 2 \n");
        player2.attack(player1);
        player1.display();
        player2.display();
    }
}

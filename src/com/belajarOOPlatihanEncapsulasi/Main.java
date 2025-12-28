package com.belajarOOPlatihanEncapsulasi;


class Player {
    private String nama;
    private int baseHealth;
    private int baseAttack;
    private int level;
    private int incrementHealth;
    private int incrementAttack;
    private boolean isAlive; // Menandakan apakah player masih hidup atau tidak

    // Menyimpan total damage yang diterima player
    private int totalDamage;

    //ini adalah object member
    private Armor armor;
    private Weapon weapon;


    public Player (String nama) {
        this.nama =  nama; // Inisialisasi nama player
        this.baseHealth = 100; // Inisialisasi base health
        this.baseAttack = 100; // Inisialisasi base attack
        this.level = 1; // Inisialisasi level player
        this.incrementHealth = 20; // Inisialisasi increment health
        this.incrementAttack = 20; // Inisialisasi increment attack
        this.isAlive = true; // Player dianggap hidup saat dibuat
    }

    public String getNama() {
        return this.nama; // Mengembalikan nama player
    }

    public int getHealth() {
        return this.maxHealth() - this.totalDamage; // Mengembalikan health player setelah dikurangi total damage
    }

    public void display() {
        System.out.println("Nama Player: " + this.nama);
        System.out.println("Level: " + this.level);
        System.out.println("Max Health: " + this.getHealth() + " / " + this.maxHealth());
        System.out.println("Base Attack: " + this.getAttackPower());
        System.out.println("Status Alive: " + this.isAlive  + "\n");
    }

    public void attack(Player opponent) {
        // hitung damage
        int damage = this.getAttackPower();
        // print event
        System.out.println("\nPlayer " + this.nama + " is attacking " + opponent.getNama() + " with damage " + damage);
        //attack si opponent
        opponent.defence(damage);

        this.levelUp(); // Menaikkan level player setelah menyerang

    }

    public void defence(int damage) {

        //receive damage
        int defencePower = this.armor.getDefencePower();
        
        int deltaDamage;

        System.out.println(this.nama + " defence power " + defencePower);
        if(damage > defencePower) {
            deltaDamage = damage - defencePower; // Menghitung sisa damage setelah dikurangi defence
        } else {
            deltaDamage = 0; // Jika defence lebih besar atau sama dengan damage, tidak ada damage yang diterima
        }

        System.out.println("damage yang diterima: " + deltaDamage);

        //adding total damage
        this.totalDamage += deltaDamage; // Menambahkan total damage yang diterima

        //cek apakah player masih hidup
        if(this.getHealth() <= 0) {
            this.isAlive = false; // Jika health kurang dari atau sama dengan 0, player dianggap mati
            this.totalDamage = this.maxHealth(); // Set total damage ke max health untuk menandakan player mati
        } 


       this.display();

    }

    private int getAttackPower() {
        return this.baseAttack + this.level * this.incrementAttack + this.weapon.getAttack(); // Menghitung attack power player
    }

    private void levelUp(){
        this.level++; // Menaikkan level player
        
    }

    public void setArmor(Armor armor) {
        this.armor = armor; // Mengatur armor player
         
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon; // Mengatur weapon player
    }


    public int maxHealth() {
       return this.baseHealth + this.level * this.incrementHealth +  this.armor.getAddHealth();
    }


}


class Weapon {
    private String nama;
    private int attack;


    public Weapon(String nama, int attack) {
        this.nama = nama; // Inisialisasi nama weapon
        this.attack = attack; // Inisialisasi attack weapon
    }

    public int getAttack() {
        return this.attack; // Mengembalikan attack weapon
    }
}


class Armor{
    private String nama;
    private int strength;
    private int health;

    public Armor(String nama, int strength, int health) {
        this.nama = nama; // Inisialisasi nama armor
        this.strength = strength; // Inisialisasi strength armor
        this.health = health; // Inisialisasi addHealth armor
    }

    
    public int getAddHealth() {
        return this.strength*10+this.health; // Mengembalikan strength armor
    }

    public int getDefencePower() {
        return this.strength * 2; // Mengembalikan defence power armor
    }
}


 
public class Main {
    public static void main(String[] args) {
     
       Player player1 = new Player("marni");
       Armor armor1 = new Armor("Armor Kuning", 5, 100);
       Weapon weapon1 = new Weapon("Pedang Emas", 10);
       player1.setArmor(armor1); // Mengatur armor untuk player1
       player1.setWeapon(weapon1); // Mengatur weapon untuk player1  

       Player player2 = new Player("budi");
       Armor armor2 = new Armor("Armor Merah", 1, 40);
       Weapon weapon2 = new Weapon("Pedang Perak jilong", 40);
       player2.setArmor(armor2); // Mengatur armor untuk player2
       player2.setWeapon(weapon2); // Mengatur weapon untuk player2

       player1.display();
       player2.display();

       player1.attack(player2); // Player 1 menyerang Player 2
       player2.attack(player1); // Player 2 menyerang Player 1
       player1.attack(player2); // Player 1 menyerang Player 2 lagi



    }
}
 
package com.belajarOOPPublikANDPrivatKeywords;

class Player {
    String nama; // default

    public int exp; // public, bisa diakses dari mana saja
    private int health; // private, hanya bisa diakses dalam class ini

    Player(String nama, int exp, int health) {
        this.nama = nama;
        this.exp = exp;
        this.health = health; 
    }


    //default modifier accsess
    void display() {
        tambahExp(); //contoh mengakses private method
        System.out.println("\nNama: " + this.nama);
        System.out.println("Exp:\t" + this.exp);
        System.out.println("Health:\t" + this.health);//membaca tetapi di dalam class ini
    }

    //public
    public void ubahNama(String namaBaru) {
        this.nama = namaBaru; // mengubah nama player
    }
    

    //private
    private void tambahExp() {
        this.exp += 100; // menambah exp player
    }
}



public class Main {
    public static void main(String[] args){

        Player player1 = new Player("Kairi", 0, 100);

        //default 
        System.out.println("Nama Player 1: " + player1.nama); // membaca data
        player1.nama = "kiboy"; // mengubah data
        System.out.println("Nama Player 1: " + player1.nama); // membaca data

        //public
        System.out.println("Exp Player 1: " + player1.exp); // membaca data
        player1.exp = 100; // mengubah data
        System.out.println("Exp Player 1: " + player1.exp); // membaca data

        //private (tidak bisa diakses dari luar class)
        // System.out.println("Health Player 1: " + player1.health); // membaca data
        // player1.health = 80; // mengubah data
        // System.out.println("Health Player 1: " + player1.health); // membaca data


        //method

        //default
        player1.display(); // menampilkan data


        //public
        player1.ubahNama("Kairi Baru"); // mengubah nama player
        player1.display(); // menampilkan data setelah mengubah nama


        //private
        // player1.tambahExp(); // tidak bisa diakses dari luar class
    }
}

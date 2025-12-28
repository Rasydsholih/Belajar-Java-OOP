package com.belajarOOPPolymorphism;

public class Hero {
    String nama;

    Hero(String nama) {
        this.nama = nama;
    }

    void display() {
        System.out.println("Nama Hero: " + this.nama);
    }

    void attack(Hero Enemy) {
        System.out.println("Hero " + this.nama + " attack " + Enemy.nama);
    }
}

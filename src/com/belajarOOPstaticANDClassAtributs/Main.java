package com.belajarOOPstaticANDClassAtributs;


class Display{

    static String type = "Display"; 
    private String nama;

    Display(String nama) {
        this.nama = nama; // Inisialisasi nama display
    }

    void show() {
        System.out.println("Display: " + this.nama); // Menampilkan nama display
    }
}


public class Main {
    public static void main(String[] args) {

        Display display1 = new Display("Monitor");
        display1.show(); // Menampilkan nama display

        Display display2 = new Display("Televisi");
        display2.show(); // Menampilkan nama display

        //tampilkan static variable atau class variable
        System.out.println("\nMenampilkan static variable");
        System.out.println("Tipe Display: " + display1.type); // Menampilkan tipe display
        System.out.println("Tipe Display: " + display2.type); // Menampilkan tipe display
        System.out.println("Tipe Display: " + Display.type); // Menampilkan tipe display melalui class

    }
}

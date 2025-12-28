package com.belajarOOPEncapsulasiGetterANDSetter;

class Data {
    public int intPublic;
    private int intPrivate;
    private double doublePrivate;

    public Data() {
        this.intPublic = 0;
        this.intPrivate = 20;
    }


    void display() {
        System.out.println("Nilai intPublic: " + this.intPublic);
        System.out.println("Nilai intPrivate: " + this.intPrivate);
        System.out.println("Nilai doublePrivate: " + this.doublePrivate);
    }


    //getter
    public int getIntPrivate() {
        return this.intPrivate; // mengembalikan nilai private
    }


    //setter
    public void setDoublePrivate(double doublePrivate) {
        this.doublePrivate = doublePrivate; // mengubah nilai private
    }
}

class Lingkaran{
    private double diameter;

    Lingkaran(double diameter) {
        this.diameter = diameter;
    }

    //Setter
    public void setJari2(double jari2){
        this.diameter = jari2 * 2; // mengubah diameter berdasarkan jari-jari
    }


    //getter
    public double getJari2() {
        return this.diameter / 2; // mengembalikan jari-jari
    }


    //getter
    public double getLuas() {
        return 3.14 * diameter * diameter / 4; // menghitung luas lingkaran   
    }
}




public class Main {
    public static void main(String[] args) {


        Data object = new Data();

        //public read and write
        object.intPublic = 15; // mengubah nilai public (Writing)
        System.out.println("\nNilai intPublic: " + object.intPublic + "\n"); // membaca nilai (Reading)


        //read only (kita bisa menggunakan GETTER)
        int angka = object.getIntPrivate(); // membaca nilai private (Reading)
        System.out.println("Getter: " + angka + "\n"); // menampilkan nilai private


        //write only (kita tidak bisa mengubah nilai private secara langsung dan hanya bisa menulis menggunakan Setter)
        object.setDoublePrivate(3.14); // mengubah nilai private (Writing)
        object.display(); // menampilkan semua nilai private dan public


        // gabungkan read and write dengan getter dan setter
        Lingkaran object2 = new Lingkaran(5);
        System.out.println("Jari-jari awal: " + object2.getJari2()); // membaca jari-jari
        object2.setJari2(10); // mengubah jari-jari
        System.out.println("Jari-jari setelah diubah: " + object2.getJari2()); // membaca jari-jari setelah diubah
        System.out.println("Luas : " + object2.getLuas()); // membaca luas setelah diubah



    }
}

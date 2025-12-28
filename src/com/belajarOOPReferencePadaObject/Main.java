package com.belajarOOPReferencePadaObject;

class Buku {
    String judul;
    String penulis;


    Buku(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }   


    void display() {
        System.out.println("\nJudul\t: " + this.judul);
        System.out.println("Penulis\t: " + this.penulis);
    }
}

public class Main {
    public static void main(String[] args) throws Exception {

        Buku dataBuku1 = new Buku("Cara maen mm", "kairi");
        dataBuku1.display();


        //menampilkan address buku
        String addressBuku1 = Integer.toHexString(System.identityHashCode(dataBuku1));
        System.out.println("Address Buku 1: " + addressBuku1);


        // assignment object
        Buku dataBuku2 = dataBuku1;
        dataBuku2.display();
        //menampilkan address buku
        String addressBuku2 = Integer.toHexString(System.identityHashCode(dataBuku2));
        System.out.println("Address Buku 2: " + addressBuku2);



        // karena buku1 dan buku2 berada pada address atau referensi yang sama 
        dataBuku1.judul = "Cara bermain EXP";
        dataBuku1.display();
        dataBuku2.display();

        //kita akan memasikan object kedalam method
        fungsi(dataBuku2);
        dataBuku1.display();
        dataBuku2.display();

    }


    public static void fungsi(Buku dataBuku) {
        String addressBuku = Integer.toHexString(System.identityHashCode(dataBuku));
        System.out.println("\nAddress Buku di dalam fungsi: " + addressBuku);
        dataBuku.penulis = "haruki mahalkami";  
    }
}

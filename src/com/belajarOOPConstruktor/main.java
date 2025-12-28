package com.belajarOOPConstruktor;


//class tanpa constructor/ class polos
class Polos {
    String dataString ;
    int dataInt;
}


//Class dengan constructor
class Mahasiswa{
    String Nama;
    String Nim;
    String Jurusan;

    // Constructor dipanggil saat objek dibuat
    // Mahasiswa(){
    //     System.out.println("ini adalah constructor");
    // }

    // costructor dengan parameter
    Mahasiswa(String inputNama, String inputNim, String inputJurusan){
        Nama = inputNama;
        Nim = inputNim;
        Jurusan = inputJurusan;

        System.out.println("Nama : " + Nama);
        System.out.println("Nim : " + Nim);
        System.out.println("Jurusan : " + Jurusan);
        
    }
}


public class main {
    public static void main(String[] args) throws Exception {

        Mahasiswa mahasiswa1 = new Mahasiswa("Budi", "123456789", "Teknik Informatika"  );
        Mahasiswa mahasiswa2 = new Mahasiswa("Andi", "987654321", "Teknik Sipil"  );
        

        
       
        // Polos objePolos = new Polos();
        // objePolos.dataString = "Data String";
        // objePolos.dataInt = 100;

        // System.out.println("Data String: " + objePolos.dataString);
        // System.out.println("Data Int: " + objePolos.dataInt);
    }
}

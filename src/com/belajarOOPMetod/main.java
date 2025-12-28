package com.belajarOOPMetod;

class Mahasiswa {

    //data member
    String Nama;
    String NIM;

    // Constructor 
    Mahasiswa(String inputNama, String inputNIM) {
        this.Nama = inputNama;
        NIM = inputNIM;
    }

    //method tanpa return dan tanpa parameter
    void show(){
        System.out.println("Nama: " + this.Nama);
        System.out.println("NIM: " + this.NIM);
    }

    //method dengan return dan dengan parameter
    void setNama(String namaBaru) {
        this.Nama = namaBaru;
    }

    //method dengan return dan tanpa parameter
    String getNama() {
        return this.Nama;
    }

    String getNIM() {
        return this.NIM;
    }

    //method dengan return dan dengan parameter
    String sayHi(String message){
        return message + " nama saya adaalah " + this.Nama;
    }

}



public class main {
    public static void main(String[] args) throws Exception {
        Mahasiswa mahasiswa1 = new Mahasiswa("Budi", "123456789");
        // System.out.println("Nama: " + mahasiswa1.Nama);
        // System.out.println("NIM: " + mahasiswa1.NIM);

        //method
        mahasiswa1.show();
        mahasiswa1.setNama("Andi");
        mahasiswa1.show();

        System.out.println("Nama: " + mahasiswa1.getNama());
        System.out.println("NIM: " + mahasiswa1.getNIM());


        String data = mahasiswa1.sayHi("Selamat Siang ");
        System.out.println(data);
    }


}

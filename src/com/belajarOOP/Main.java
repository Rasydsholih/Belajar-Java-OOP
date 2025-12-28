package com.belajarOOP;

//membuat class sebagai template
class Mahasiswa{
    String nama;
    String NIM;
    String jurusan;
    double IPK;
    int umur;

}


public class Main {
    public static void main(String[] args) throws Exception {
        
        //instantiasi / membuat objek dari class Mahasiswa
        Mahasiswa mahasiswa1 = new Mahasiswa();
        mahasiswa1.nama = "Budi";
        mahasiswa1.NIM = "123456789";
        mahasiswa1.jurusan = "Teknik Informatika";
        mahasiswa1.IPK = 3.75;
        mahasiswa1.umur = 20;

        //menampilkan data mahasiswa
        System.out.println("Nama : " + mahasiswa1.nama);
        System.out.println("NIM : " + mahasiswa1.NIM);
        System.out.println("IPK : " + mahasiswa1.IPK);
        System.out.println("Jurusan : " + mahasiswa1.jurusan);
        System.out.println("Umur : " + mahasiswa1.umur);    
        
        
        Mahasiswa mahasiswa2 = new Mahasiswa();
        mahasiswa2.nama = "iki";
        mahasiswa2.NIM = "1234939304";
        mahasiswa2.jurusan = "Teknik Hukum";
        mahasiswa2.IPK = 3.80;
        mahasiswa2.umur = 27;

        //menampilkan data mahasiswa
        System.out.println("Nama : " + mahasiswa2.nama);
        System.out.println("NIM : " + mahasiswa2.NIM);
        System.out.println("IPK : " + mahasiswa2.IPK);
        System.out.println("Jurusan : " + mahasiswa2.jurusan);
        System.out.println("Umur : " + mahasiswa2.umur);        
    }
}

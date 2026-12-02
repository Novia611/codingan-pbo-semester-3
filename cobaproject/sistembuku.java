package cobaproject;

import java.util.Scanner;

public class sistembuku {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        // data buku pertama
        System.out.println("Input Data Buku 1");
        System.out.print("Judul        : ");
        String judul1 = input.nextLine();
        System.out.print("Penulis      : ");
        String penulis1 = input.nextLine();
        System.out.print("Tahun Terbit : ");
        int tahun1 = input.nextInt();
        input.nextLine();
 
        // data buku kedua
        System.out.println();
        System.out.println("Input Data Buku 2");
        System.out.print("Judul        : ");
        String judul2 = input.nextLine();
        System.out.print("Penulis      : ");
        String penulis2 = input.nextLine();
        System.out.print("Tahun Terbit : ");
        int tahun2 = input.nextInt();
        input.nextLine();
 
        // membuat objek buku
        bukusiswa b1 = new bukusiswa(judul1, penulis1, tahun1);
        bukusiswa b2 = new bukusiswa(judul2, penulis2, tahun2);
 
        // menampilkan info masing-masing buku
        System.out.println();
        b1.tampilkanInfo();
        b2.tampilkanInfo();
        input.close();
    }
    
}

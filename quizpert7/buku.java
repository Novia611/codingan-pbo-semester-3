package quizpert7;

import java.util.Scanner;

public class buku {
    public String judul;
    public String penulis;
    public int tahunTerbit;
 
    public buku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }
 
    public void tampilkanInfo() {
        System.out.println("=== DATA BUKU ===");
        System.out.println("Judul        : " + judul);
        System.out.println("Penulis      : " + penulis);
        System.out.println("Tahun Terbit : " + tahunTerbit);
        System.out.println();
    }
public static void main(String[]args){
    Scanner input = new Scanner(System.in);

    System.out.println("====Data Buku1====");
    System.out.print("Judul Buku : ");
    String judul1 = input.nextLine();
    System.out.print("Penulis : ");
    String penulis1 = input.nextLine();
    System.out.print("Tahun Terbit : ");
    int tahun1 = input.nextInt();
    input.nextLine();

    System.out.println("====Data Buku2====");
    System.out.print("Judul Buku : ");
    String judul2 = input.nextLine();
    System.out.print("Penulis: ");
    String penulis2 = input.nextLine();
    System.out.print("Tahun Terbit : ");
    int tahun2 = input.nextInt();
    input.nextLine();

    buku buku1 = new buku(judul1, penulis1, tahun1);
    buku buku2 = new buku(judul2, penulis2, tahun2);

    System.out.println();
    buku1.tampilkanInfo();
    System.out.println();
    buku2.tampilkanInfo();

    input.close();
}
    
    
}

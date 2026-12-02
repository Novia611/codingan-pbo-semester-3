package Pertemuan2;

public class luassegitiga {
     static int hitungLuas(int alas, int tinggi) {
        return alas * tinggi / 2;
    }
     public static void main(String[] args) {
        int alas = 10;
        int tinggi = 5;
        int luas = hitungLuas(alas, tinggi);

        System.out.println("Alas = " + alas + ", Tinggi = " + tinggi);
        System.out.println("Luas Segitiga = " + luas);
    }
    
}

package pertemuan3;

import java.util.Scanner;

public class Namahari {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Masukkan kode hari (0-6): ");
        int kode = input.nextInt();
 
        switch (kode) {
            case 0:
                System.out.println("Hari: Minggu");
                break;
            case 1:
                System.out.println("Hari: Senin");
                break;
            case 2:
                System.out.println("Hari: Selasa");
                break;
            case 3:
                System.out.println("Hari: Rabu");
                break;
            case 4:
                System.out.println("Hari: Kamis");
                break;
            case 5:
                System.out.println("Hari: Jumat");
                break;
            case 6:
                System.out.println("Hari: Sabtu");
                break;
            default:
                System.out.println("Kode tidak valid (harus 0-6)");
        }
        input.close();
    }
    
}

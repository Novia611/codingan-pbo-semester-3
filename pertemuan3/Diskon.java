package pertemuan3;

import java.util.Scanner;

public class Diskon {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Masukkan jumlah pembelian (Rp): ");
        double pembelian = input.nextDouble();
 
        double persenDiskon;
        if (pembelian >= 1000000) {
            persenDiskon = 20;
        } else if (pembelian >= 500000) {
            persenDiskon = 15;
        } else if (pembelian >= 100000) {
            persenDiskon = 10;
        } else {
            persenDiskon = 0;
        }
 
        double potongan = pembelian * persenDiskon / 100;
        double totalBayar = pembelian - potongan;
 
        System.out.println("Diskon        : " + persenDiskon + "%");
        System.out.println("Potongan      : Rp " + potongan);
        System.out.println("Total bayar   : Rp " + totalBayar);
        input.close();
    }
    
}

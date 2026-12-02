package projectmandiri;

import java.util.Scanner;

public class Sistemroti {
    static Scanner input = new Scanner(System.in);
 
    public static void main(String[] args) {
        menuroti roti1 = new rotimanis("Roti Coklat", 5000,"Coklat");
        menuroti roti2 = new rotikeju("Roti coklat Keju", 4000,"Cheddar");
        menuroti roti3 = new rotikopi("Roti Kopi", 3000,"Normal");
 
        String ulang = "y";
 
        while (ulang.equalsIgnoreCase("y")) {
            pemesananroti pesan = new pemesananroti();
 
            System.out.println("================");
            System.out.println("    Toko Roti   ");
            System.out.println("================");
            System.out.println("No.   NAMA ROTI   HARGA");
            System.out.println("1. " + roti1.getNama() + " Rp " + roti1.getHarga() + "(" + roti1.getDeskripsi()+")");
            System.out.println("2. " + roti2.getNama() + " Rp " + roti2.getHarga() + "(" + roti2.getDeskripsi()+")");
            System.out.println("3. " + roti3.getNama() + " Rp " + roti3.getHarga()+ "(" + roti3.getDeskripsi()+")");
 
            System.out.print("Pilih Roti (1-3) : ");
            int pilihan = input.nextInt();
 
            if (pilihan == 1) {
                pesan.setRoti(roti1);
            } else if (pilihan == 2) {
                pesan.setRoti(roti2);
            } else if (pilihan == 3) {
                pesan.setRoti(roti3);
            } else {
                System.out.println("Pilihan Roti Tidak Tersedia\n");
                input.nextLine();
                continue;
            }
 
            System.out.print("Jumlah Beli : ");
            pesan.setJumlah(input.nextInt());
 
            System.out.println("Total harga : Rp " + pesan.getTotal());
            System.out.println("Diskon : Rp " + pesan.getDiskon());
            System.out.println("Total Setelah Diskon : Rp " + pesan.getTotalBayar());
 
            System.out.print("Uang bayar : Rp ");
            pesan.setBayar(input.nextInt());
            input.nextLine();
 
            if (pesan.getBayar() < pesan.getTotalBayar()) {
                System.out.println("Uang kurang Rp " + (pesan.getTotalBayar() - pesan.getBayar()) + ", Transaksi Dibatalkan");
            } else {
                pesan.cetakStruk();
                pesan.catatTransaksi();
            }
 
            System.out.print("Beli lagi ? (y/n) : ");
            ulang = input.nextLine();
            System.out.println();
        }
 
        System.out.println("Pesanan Selesai");
 
        System.out.println();
        System.out.println("Jumlah menu roti     : " + menuroti.getJumlahMenu());
        System.out.println("Total transaksi      : " + pemesananroti.getTotalTransaksi());
        System.out.println("Total pendapatan     : Rp " + pemesananroti.getTotalPendapatan());
 
        memorymanagement.jalankanDemo(roti1, roti2, roti3);
        input.close();
    }
    public static void demoInheritance(menuroti roti1, menuroti roti2, menuroti roti3) {
        System.out.println();
        System.out.println("===== Demo Inheritance =====");
        menuroti[] daftar = {roti1, roti2, roti3};
        for (menuroti r : daftar) {
            
            System.out.println(r.getNama() + " -> " + r.getDeskripsi());
        }
    }
    
}

package cobaproject;

import java.util.Scanner;

public class sistemperalatan {
    static Scanner input = new Scanner(System.in);
 
    // mengubah angka jadi format rupiah, contoh 150000 -> Rp150.000
    public static String rupiah(int angka) {
        return "Rp" + String.format("%,d", angka).replace(',', '.');
    }
 
    public static void main(String[] args) {
        // input data barang
        System.out.println("=== INPUT DATA BARANG ===");
        System.out.print("Kode Barang : ");
        String kode = input.nextLine();
        System.out.print("Nama Barang : ");
        String nama = input.nextLine();
 
        int harga;
        do {
            System.out.print("Harga       : ");
            harga = input.nextInt();
            if (harga <= 0) {
                System.out.println("Harga harus lebih dari 0!");
            }
        } while (harga <= 0);
 
        int stok;
        do {
            System.out.print("Stok Awal   : ");
            stok = input.nextInt();
            if (stok < 0) {
                System.out.println("Stok tidak boleh negatif!");
            }
        } while (stok < 0);
 
        peralatan barang = new peralatan(kode, nama, harga, stok);
 
        // menu berulang sampai pilih keluar
        int pilihan;
        do {
            System.out.println();
            System.out.println("=== MENU TOKO ===");
            System.out.println("1. Tampilkan Barang");
            System.out.println("2. Tambah Stok");
            System.out.println("3. Beli Barang");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu : ");
            pilihan = input.nextInt();
            System.out.println();
 
            switch (pilihan) {
                case 1:
                    System.out.println("=== DATA BARANG ===");
                    System.out.println("Kode Barang : " + barang.getKodeBarang());
                    System.out.println("Nama Barang : " + barang.getNamaBarang());
                    System.out.println("Harga       : " + rupiah(barang.getHarga()));
                    System.out.println("Stok        : " + barang.getStok());
                    break;
 
                case 2:
                    System.out.print("Jumlah stok yang ditambah : ");
                    int tambah = input.nextInt();
                    if (barang.tambahStok(tambah)) {
                        System.out.println("Stok berhasil ditambah! Stok sekarang : " + barang.getStok());
                    } else {
                        System.out.println("Jumlah tidak valid, stok tidak berubah!");
                    }
                    break;
 
                case 3:
                    System.out.print("Jumlah barang yang dibeli : ");
                    int jumlah = input.nextInt();
 
                    if (jumlah <= 0) {
                        System.out.println("Pembelian gagal, jumlah harus lebih dari 0!");
                    } else if (jumlah > barang.getStok()) {
                        System.out.println("Pembelian gagal, stok tidak cukup! Sisa stok : " + barang.getStok());
                    } else {
                        int subtotal = barang.getHarga() * jumlah;
                        int total = barang.hitungTotal(jumlah);
                        int diskon = subtotal - total;
 
                        barang.jualBarang(jumlah);
 
                        System.out.println("=== STRUK PEMBELIAN ===");
                        System.out.println("Nama Barang : " + barang.getNamaBarang());
                        System.out.println("Harga       : " + rupiah(barang.getHarga()));
                        System.out.println("Jumlah      : " + jumlah);
                        System.out.println("Subtotal    : " + rupiah(subtotal));
                        System.out.println("Diskon 10%  : " + rupiah(diskon));
                        System.out.println("Total Bayar : " + rupiah(total));
                        System.out.println("Sisa Stok   : " + barang.getStok());
                        System.out.println("Transaksi berhasil!");
                    }
                    break;
 
                case 4:
                    System.out.println("Terima kasih, program selesai.");
                    break;
 
                default:
                    System.out.println("Menu tidak ada, pilih 1 - 4!");
            }
        } while (pilihan != 4);
    }
    
}

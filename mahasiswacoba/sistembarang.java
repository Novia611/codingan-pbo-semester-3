package mahasiswacoba;

import java.util.Scanner;

public class sistembarang {
    static String rupiah(double nilai) {
        return "Rp" + String.format("%,.0f", nilai).replace(',', '.');
    }
 
    static void tampilkanBarang(menubarang b) {
        System.out.println("=== DATA BARANG ===");
        System.out.println("Kode Barang : " + b.getKodeBarang());
        System.out.println("Nama Barang : " + b.getNamaBarang());
        System.out.println("Harga       : " + rupiah(b.getHarga()));
        System.out.println("Stok        : " + b.getStok());
        System.out.println();
    }
 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        menubarang barang = new menubarang("BRG001", "Keyboard", 150000, 10);
 
        int pilihan;
        do {
            System.out.println("=== MENU TOKO ===");
            System.out.println("1. Tampilkan Barang");
            System.out.println("2. Tambah Stok");
            System.out.println("3. Beli Barang");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
 
            if (!input.hasNextInt()) {
                System.out.println("Input harus berupa angka!\n");
                input.next();
                pilihan = 0;
                continue;
            }
            pilihan = input.nextInt();
            System.out.println();
 
            switch (pilihan) {
                case 1:
                    tampilkanBarang(barang);
                    break;
 
                case 2:
                    System.out.print("Jumlah stok yang ditambah: ");
                    int tambah = input.nextInt();
                    if (barang.tambahStok(tambah)) {
                        System.out.println("Stok berhasil ditambah! Stok sekarang: " + barang.getStok());
                    }
                    System.out.println();
                    break;
 
                case 3:
                    System.out.print("Jumlah yang dibeli: ");
                    int jumlah = input.nextInt();
 
                    // Hitung dulu sebelum stok berkurang
                    double subtotal = barang.hitungSubtotal(jumlah);
                    double diskon = barang.hitungDiskon(jumlah);
                    double total = barang.hitungTotal(jumlah);
 
                    if (barang.jualBarang(jumlah)) {
                        System.out.println();
                        System.out.println("=== STRUK PEMBELIAN ===");
                        System.out.println("Nama Barang : " + barang.getNamaBarang());
                        System.out.println("Harga       : " + rupiah(barang.getHarga()));
                        System.out.println("Jumlah      : " + jumlah);
                        System.out.println("Subtotal    : " + rupiah(subtotal));
                        System.out.println("Diskon 10%  : " + rupiah(diskon));
                        System.out.println("Total Bayar : " + rupiah(total));
                        System.out.println("Sisa Stok   : " + barang.getStok());
                        System.out.println("Transaksi berhasil!");
                    } else {
                        System.out.println("Transaksi gagal!");
                    }
                    System.out.println();
                    break;
 
                case 4:
                    System.out.println("Terima kasih!");
                    break;
 
                default:
                    System.out.println("Menu tidak valid!\n");
            }
        } while (pilihan != 4);
 
        input.close();
    }
}

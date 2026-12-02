package pertemuan3;

import java.util.Scanner;

public class cobaroti {
    static Scanner input = new Scanner (System.in);

    static String nama1 = "Roti Coklat";
    static int harga1 = 5000;

    static String nama2 = "Roti Keju";
    static int harga2 = 10000;

    static String nama3 = "Roti coklat keju";
    static int harga3 = 7000;

public static void tampilkandaftar(){
    System.out.println("=======================");
    System.out.println("      Toko Roti        ");
    System.out.println("=======================");
    System.out.println("No   Nama Roti     Harga ");
    System.out.println("1." + nama1 + "    Rp" + harga1 );
    System.out.println("2." + nama2 + "    Rp " + harga2 );
    System.out.println("3." + nama3 + "    Rp " + harga3);
    System.out.println("========================");

}

public static void cetakstruk(String nama, int harga,int jumlah, int total, int bayar, int kembali){
    System.out.println("=========================");
    System.out.println("      Struk Pembelian    ");
    System.out.println("============================");
    System.out.println("Nama Roti : "+nama);
    System.out.println("Harga : Rp "+harga);
    System.out.println("Jumlah : "+jumlah);
    System.out.println("---------------------------");
    System.out.println("Total : " +total);
    System.out.println("Bayar : Rp " +bayar);
    System.out.println("Kembali : Rp " +kembali);

}
public static void main(String[]args){
   String ulang = "y";

while(ulang.equalsIgnoreCase ("y")){
    
    tampilkandaftar();

    System.out.println("pilih roti (1-3):");
    int pilihan = input.nextInt();

    String Nama = " ";
    int harga = 0;

    if (pilihan == 1){
        Nama = nama1;
        harga = harga1;

    }else if (pilihan == 2){
        Nama = nama2;
        harga = harga2;

    }else if (pilihan == 3){
        Nama = nama3;
        harga = harga3;

    }else{
        System.out.print(" Roti tidak tersedia ");
        input.nextLine();
        continue;
    }
    System.out.print("JUMLAH BELI : ");
    int jumlah = input.nextInt();

    int total = harga * jumlah;

    System.out.println("Total harga : Rp"+harga);

    System.out.print("uang bayar   : Rp");
    int bayar = input.nextInt();
    input.nextLine();

    if(bayar < total){
        System.out.println("Uang kurang = Rp " + (total - bayar) + ".Transaksi di batalkan");

    }else{
        int kembalian = total - harga;

        cetakstruk(Nama,harga,jumlah,total,bayar,kembalian);

    }   
    System.out.print("Beli lagi? (y/n) : ");
    ulang = input.nextLine();

}
System.out.println("Program Selesai:)");
input.close();
}

}
    
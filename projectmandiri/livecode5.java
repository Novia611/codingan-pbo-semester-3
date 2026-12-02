package projectmandiri;

import java.util.Scanner;

public class livecode5 {
    static Scanner input =new Scanner(System.in);

    static String nama1=("Roti Coklat");
    static int harga1=(5000);

    static String nama2=("Roti Coklat Keju");
    static int harga2 =(4000);

    static String nama3=("Roti kopi");
    static int harga3= (3000);


    public static void tampilkandaftar(){
    System.out.println("================");
    System.out.println("    Toko Roti   ");
    System.out.println("================");
    System.out.println("No.   NAMAROTI   HARGA");
    System.out.println("1." +nama1+ "Rp"+harga1);
    System.out.println("2." +nama2+ "Rp"+harga2);
    System.out.println("3." +nama3+ "Rp"+harga3);
}
public static void cetakstruk(String nama,int harga,int jumlah,int total,int diskon,int bayar, int kembalian,int totalBayar){
    System.out.println("==================");
    System.out.println("   Cetak Struk    ");
    System.out.println("==================");
    System.out.println("Nama Roti"+nama);
    System.out.println("harga :  Rp"+harga);
    System.out.println("jumlah : "+jumlah);
    System.out.println("------------------");
    System.out.println("Total :  Rp"+total);
    System.out.println("Diskon : Rp "+diskon);
    System.out.println("Total Setelah Diskon : Rp "+totalBayar);
    System.out.println("bayar :  Rp "+bayar);
    System.out.println("Kembali :  Rp "+kembalian);
    System.out.println("=============================");
    System.out.println(" Terimakasih Sudah Berbelanja ");
    System.out.println("==============================");
}
public static void main(String[]args){
 String ulang ="y";
 
 while(ulang.equalsIgnoreCase("y")){

    tampilkandaftar();
    
    System.out.println("pilih Roti (1-3)");
    int pilihan = input.nextInt();

    String nama ="";
    int harga=0;

    if(pilihan==1){
                nama = nama1;
                harga = harga1;

            }else if(pilihan==2){
                nama = nama2;
                harga = harga2;

            }else if(pilihan==3){
                nama = nama3;
                harga = harga3;

            }else{
                System.out.println("Pilihan Roti Tidak Tersedia");
                input.nextLine();
                continue;
             }
             System.out.print("Jumlah Beli : ");
             int jumlah = input.nextInt();

             int total = jumlah * harga;
             int diskon = 0;
             int totalBayar;

             int bayar;
             if(jumlah >= 10){
                diskon = total *10/ 100;
             }else{
                diskon = 0;
             }
             totalBayar = total - diskon;

             System.out.println("Total harga : Rp "+total);
             System.out.println("Diskon : Rp "+diskon);
             System.out.println("Total Setelah Diskon : Rp "+totalBayar);

             System.out.print("Uang bayar : Rp");
             bayar = input.nextInt();
             input.nextLine();

             if(bayar < totalBayar){
               System.out.println("Uang kurang Rp"+(total-bayar)+"Transaksi Di Batalkan");
             }
             else{
                int kembalian = bayar-totalBayar;
                cetakstruk(nama, harga, jumlah, total, diskon, bayar, kembalian, totalBayar);
             }

             System.out.println("Beli lagi ?(y/n)");
             ulang = input.nextLine();
        }
        System.out.println("Pesanan Selesai");
        input.close();
        
    }

    
}

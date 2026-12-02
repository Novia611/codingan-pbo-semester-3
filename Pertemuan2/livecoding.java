package Pertemuan2;
import java.util.Scanner;
public class livecoding {
    public static void main(String[]args){
        Scanner intput = new Scanner(System.in);

        int alas,tinggi,rumus;

        System.out.println("=== Luas Jajar Genjang ===");
        System.out.print("masukan alas");
        alas= intput.nextInt();
        System.out.print("masukan tinggi");
        tinggi= intput.nextInt();

        rumus = alas * tinggi;

        System.out.println("rumus jajar genjang " + rumus);

    }
    
    
}

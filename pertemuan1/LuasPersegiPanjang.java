package pertemuan1; 
import java.util.Scanner;
public class LuasPersegiPanjang {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        int panjang, lebar, rumus;

        System.out.println("=== Persegi Panjang ===");
        System.out.print("masukan panjang" );
        panjang = input.nextInt();                                 
        System.out.print("masukan lebar");
        lebar = input.nextInt();

        rumus = panjang * lebar;

        System.out.println("rumus persegi panjang adalah " + rumus);



    }
    
    } 
        
    
    


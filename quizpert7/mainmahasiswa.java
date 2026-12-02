package quizpert7;
import java.util.Scanner;
public class mainmahasiswa{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("NIM          : ");
        String nim = input.nextLine();
        System.out.print("Nama         : ");
        String nama = input.nextLine();
        System.out.print("Nilai Tugas  : ");
        int tugas = input.nextInt();
        System.out.print("Nilai UTS    : ");
        int uts = input.nextInt();
        System.out.print("Nilai UAS    : ");
        int uas = input.nextInt();

        mahasiswa mainmahasiswa= new mahasiswa(nim, nama, tugas, uts, uas);

        System.out.println();
        mainmahasiswa.tampilkanData();

        input.close();
    }

}
    


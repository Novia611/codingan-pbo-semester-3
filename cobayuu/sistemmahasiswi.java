package cobayuu;

import java.util.Scanner;

public class sistemmahasiswi {
    static Scanner sc = new Scanner(System.in);
 
    // Membaca angka bulat; mengulang jika bukan angka
    static int bacaInt(String label) {
        while (true) {
            System.out.print(label);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka!");
            }
        }
    }
 
    // Membaca nilai 0-100; mengulang jika tidak valid
    static int bacaNilai(String label) {
        while (true) {
            int n = bacaInt(label);
            if (n >= 0 && n <= 100) return n;
            System.out.println("Nilai tidak valid! Harus 0 - 100.");
        }
    }
 
    public static void main(String[] args) {
        System.out.print("NIM          : ");
        String nim = sc.nextLine();
        System.out.print("Nama         : ");
        String nama = sc.nextLine();
        int tugas = bacaNilai("Nilai Tugas  : ");
        int uts   = bacaNilai("Nilai UTS    : ");
        int uas   = bacaNilai("Nilai UAS    : ");
 
        mahasiswi mhs = new mahasiswi(nim, nama, tugas, uts, uas);
        System.out.println();
        mhs.tampilkanData();
 
        // Uji setter: perubahan nilai tidak valid harus ditolak
        System.out.println();
        System.out.print("Ingin mengubah nilai UAS? (y/n): ");
        if (sc.nextLine().trim().equalsIgnoreCase("y")) {
            int baru = bacaInt("Nilai UAS baru: ");
            if (mhs.setNilaiUAS(baru)) {
                System.out.println("Nilai UAS berhasil diubah.\n");
                mhs.tampilkanData();
            } else {
                System.out.println("Perubahan ditolak! Nilai harus 0 - 100.");
            }
        }
        sc.close();
    }
    
}

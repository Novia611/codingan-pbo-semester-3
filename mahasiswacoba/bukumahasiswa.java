package mahasiswacoba;

public class bukumahasiswa {
    private String judul;
    private String penulis;
    private int tahunTerbit;
 
    // Constructor: menginisialisasi seluruh atribut
    public bukumahasiswa(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }
 
    public void tampilkanInfo() {
        System.out.println("=== DATA BUKU ===");
        System.out.println("Judul        : " + judul);
        System.out.println("Penulis      : " + penulis);
        System.out.println("Tahun Terbit : " + tahunTerbit);
        System.out.println();
    }
}

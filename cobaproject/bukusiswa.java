package cobaproject;

public class bukusiswa {
    private String judul;
    private String penulis;
    private int tahunTerbit;
 
    // constructor
    public bukusiswa(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }
 
    // method untuk menampilkan data buku
    public void tampilkanInfo() {
        System.out.println("=== DATA BUKU ===");
        System.out.println("Judul        : " + judul);
        System.out.println("Penulis      : " + penulis);
        System.out.println("Tahun Terbit : " + tahunTerbit);
        System.out.println();
    }
    
}

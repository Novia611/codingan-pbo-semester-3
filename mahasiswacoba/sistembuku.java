package mahasiswacoba;

public class sistembuku{
    public static void main(String[] args) {
        bukumahasiswa buku1 = new bukumahasiswa("Pemrograman Java", "Andi", 2024);
        bukumahasiswa buku2 = new bukumahasiswa("Dasar Pemrograman", "Budi", 2023);
 
        buku1.tampilkanInfo();
        buku2.tampilkanInfo();
    }
    
}

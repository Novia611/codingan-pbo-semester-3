package mahasiswacoba;

public class sistemmahasiswi {
     public static void main(String[] args) {
        // Kondisi normal
        mahasiswi mahasiswi = new mahasiswi("2026001", "Sinta", 80, 75, 90);
        mahasiswi.tampilkanData();
 
        // Uji input tidak valid: harus ditolak, nilai lama tetap
        System.out.println("--- Uji input tidak valid ---");
        mahasiswi.setNilaiUTS(150);
        mahasiswi.setNilaiUAS(-10);
        mahasiswi.tampilkanData();
 
        // Uji perubahan valid
        System.out.println("--- Uji perubahan valid ---");
        mahasiswi.setNilaiUAS(50);
        mahasiswi.tampilkanData();
    }
    
}

package mahasiswacoba;

public class mahasiswi {
    private String nim;
    private String nama;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;
 
    public mahasiswi(String nim, String nama, double nilaiTugas, double nilaiUTS, double nilaiUAS) {
        this.nim = nim;
        this.nama = nama;
        // Lewat setter agar validasi 0-100 tetap berlaku saat objek dibuat
        setNilaiTugas(nilaiTugas);
        setNilaiUTS(nilaiUTS);
        setNilaiUAS(nilaiUAS);
    }
 
    // Validasi: nilai harus 0-100
    private boolean nilaiValid(double nilai) {
        return nilai >= 0 && nilai <= 100;
    }
 
    // Getter
    public String getNim() { return nim; }
    public String getNama() { return nama; }
    public double getNilaiTugas() { return nilaiTugas; }
    public double getNilaiUTS() { return nilaiUTS; }
    public double getNilaiUAS() { return nilaiUAS; }
 
    // Setter dengan validasi (perubahan tidak valid ditolak)
    public void setNilaiTugas(double nilai) {
        if (nilaiValid(nilai)) {
            this.nilaiTugas = nilai;
        } else {
            System.out.println("[DITOLAK] Nilai Tugas harus 0-100 (input: " + nilai + ")");
        }
    }
 
    public void setNilaiUTS(double nilai) {
        if (nilaiValid(nilai)) {
            this.nilaiUTS = nilai;
        } else {
            System.out.println("[DITOLAK] Nilai UTS harus 0-100 (input: " + nilai + ")");
        }
    }
 
    public void setNilaiUAS(double nilai) {
        if (nilaiValid(nilai)) {
            this.nilaiUAS = nilai;
        } else {
            System.out.println("[DITOLAK] Nilai UAS harus 0-100 (input: " + nilai + ")");
        }
    }
 
    // Tugas 30%, UTS 30%, UAS 40%
    public double hitungNilaiAkhir() {
        return (nilaiTugas * 0.30) + (nilaiUTS * 0.30) + (nilaiUAS * 0.40);
    }
 
    // LULUS jika nilai akhir >= 60
    public String tentukanStatus() {
        return hitungNilaiAkhir() >= 60 ? "LULUS" : "TIDAK LULUS";
    }
 
    public void tampilkanData() {
        System.out.println("=== HASIL PENILAIAN MAHASISWA ===");
        System.out.println("NIM          : " + nim);
        System.out.println("Nama         : " + nama);
        System.out.println("Nilai Tugas  : " + (int) nilaiTugas);
        System.out.println("Nilai UTS    : " + (int) nilaiUTS);
        System.out.println("Nilai UAS    : " + (int) nilaiUAS);
        System.out.println();
        System.out.printf("Nilai Akhir  : %.2f%n", hitungNilaiAkhir());
        System.out.println("Status       : " + tentukanStatus());
        System.out.println();
    }
    
}

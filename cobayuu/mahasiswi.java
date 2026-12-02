package cobayuu;

public class mahasiswi {
    private String nim;
    private String nama;
    private int nilaiTugas;
    private int nilaiUTS;
    private int nilaiUAS;
 
    public mahasiswi(String nim, String nama, int nilaiTugas, int nilaiUTS, int nilaiUAS) {
        this.nim = nim;
        this.nama = nama;
        // lewat setter agar validasi 0-100 ikut berjalan
        if (!setNilaiTugas(nilaiTugas) || !setNilaiUTS(nilaiUTS) || !setNilaiUAS(nilaiUAS)) {
            throw new IllegalArgumentException("Nilai harus di antara 0 - 100");
        }
    }
 
    // Getter
    public String getNim() { return nim; }
    public String getNama() { return nama; }
    public int getNilaiTugas() { return nilaiTugas; }
    public int getNilaiUTS() { return nilaiUTS; }
    public int getNilaiUAS() { return nilaiUAS; }
 
    // Setter dengan validasi: true jika diterima, false jika ditolak
    public boolean setNilaiTugas(int nilai) {
        if (nilai < 0 || nilai > 100) return false;
        this.nilaiTugas = nilai;
        return true;
    }
 
    public boolean setNilaiUTS(int nilai) {
        if (nilai < 0 || nilai > 100) return false;
        this.nilaiUTS = nilai;
        return true;
    }
 
    public boolean setNilaiUAS(int nilai) {
        if (nilai < 0 || nilai > 100) return false;
        this.nilaiUAS = nilai;
        return true;
    }
 
    public double hitungNilaiAkhir() {
        return (nilaiTugas * 0.30) + (nilaiUTS * 0.30) + (nilaiUAS * 0.40);
    }
 
    public String tentukanStatus() {
        return hitungNilaiAkhir() >= 60 ? "LULUS" : "TIDAK LULUS";
    }
 
    public void tampilkanData() {
        System.out.println("=== HASIL PENILAIAN MAHASISWA ===");
        System.out.println("NIM          : " + nim);
        System.out.println("Nama         : " + nama);
        System.out.println("Nilai Tugas  : " + nilaiTugas);
        System.out.println("Nilai UTS    : " + nilaiUTS);
        System.out.println("Nilai UAS    : " + nilaiUAS);
        System.out.println();
        System.out.println("Nilai Akhir  : " + String.format(java.util.Locale.US, "%.2f", hitungNilaiAkhir()));
        System.out.println("Status       : " + tentukanStatus());
    }
    
}

package cobaproject;

public class mahasiswabaru {
    private String nim;
    private String nama;
    private int nilaiTugas;
    private int nilaiUTS;
    private int nilaiUAS;

    // constructor
    public mahasiswabaru(String nim, String nama, int nilaiTugas, int nilaiUTS, int nilaiUAS) {
        this.nim = nim;
        this.nama = nama;
        setNilaiTugas(nilaiTugas);
        setNilaiUTS(nilaiUTS);
        setNilaiUAS(nilaiUAS);
    }

    // getter
    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public int getNilaiTugas() {
        return nilaiTugas;
    }

    public int getNilaiUTS() {
        return nilaiUTS;
    }

    public int getNilaiUAS() {
        return nilaiUAS;
    }

    // setter nilai tugas (harus 0 - 100)
    public void setNilaiTugas(int n) {
        if (n >= 0 && n <= 100) {
            this.nilaiTugas = n;
        } else {
            System.out.println("Nilai tugas tidak valid, perubahan ditolak!");
        }
    }

    // setter nilai UTS (harus 0 - 100)
    public void setNilaiUTS(int n) {
        if (n >= 0 && n <= 100) {
            this.nilaiUTS = n;
        } else {
            System.out.println("Nilai UTS tidak valid, perubahan ditolak!");
        }
    }

    // setter nilai UAS (harus 0 - 100)
    public void setNilaiUAS(int n) {
        if (n >= 0 && n <= 100) {
            this.nilaiUAS = n;
        } else {
            System.out.println("Nilai UAS tidak valid, perubahan ditolak!");
        }
    }

    // tugas 30%, UTS 30%, UAS 40%
    public double hitungNilaiAkhir() {
        return (nilaiTugas * 0.3) + (nilaiUTS * 0.3) + (nilaiUAS * 0.4);
    }

    // LULUS jika nilai akhir >= 60
    public String tentukanStatus() {
        if (hitungNilaiAkhir() >= 60) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    // menampilkan data, nilai akhir, dan status
    public void tampilkanData() {
        System.out.println("=== HASIL PENILAIAN MAHASISWA ===");
        System.out.println("NIM          : " + nim);
        System.out.println("Nama         : " + nama);
        System.out.println("Nilai Tugas  : " + nilaiTugas);
        System.out.println("Nilai UTS    : " + nilaiUTS);
        System.out.println("Nilai UAS    : " + nilaiUAS);
        System.out.println();
        System.out.printf("Nilai Akhir  : %.2f\n", hitungNilaiAkhir());
        System.out.println("Status       : " + tentukanStatus());
    }
    
}

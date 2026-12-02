package mahasiswacoba;

public class menubarang {
    private String kodeBarang;
    private String namaBarang;
    private double harga;
    private int stok;
 
    public menubarang(String kodeBarang, String namaBarang, double harga, int stok) {
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
 
        // Harga harus > 0
        if (harga > 0) {
            this.harga = harga;
        } else {
            System.out.println("[DITOLAK] Harga harus > 0. Harga diset 1.");
            this.harga = 1;
        }
 
        // Stok awal tidak boleh negatif
        if (stok >= 0) {
            this.stok = stok;
        } else {
            System.out.println("[DITOLAK] Stok awal tidak boleh negatif. Stok diset 0.");
            this.stok = 0;
        }
    }
 
    // Getter (tanpa setter: stok hanya berubah lewat method transaksi)
    public String getKodeBarang() { return kodeBarang; }
    public String getNamaBarang() { return namaBarang; }
    public double getHarga() { return harga; }
    public int getStok() { return stok; }
 
    public boolean tambahStok(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Gagal: jumlah tambah stok harus > 0.");
            return false;
        }
        stok += jumlah;
        return true;
    }
 
    public boolean jualBarang(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Gagal: jumlah pembelian harus > 0.");
            return false;
        }
        if (jumlah > stok) {
            System.out.println("Gagal: stok tidak cukup (stok tersedia: " + stok + ").");
            return false;
        }
        stok -= jumlah;
        return true;
    }
 
    public double hitungSubtotal(int jumlah) {
        return harga * jumlah;
    }
 
    // Diskon 10% jika subtotal minimal Rp500.000
    public double hitungDiskon(int jumlah) {
        double subtotal = hitungSubtotal(jumlah);
        return subtotal >= 500000 ? subtotal * 0.10 : 0;
    }
 
    public double hitungTotal(int jumlah) {
        return hitungSubtotal(jumlah) - hitungDiskon(jumlah);
    }
    
}

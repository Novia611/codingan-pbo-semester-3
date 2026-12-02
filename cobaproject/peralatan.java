package cobaproject;

public class peralatan {
    private String kodeBarang;
    private String namaBarang;
    private int harga;
    private int stok;
 
    // constructor
    public peralatan(String kodeBarang, String namaBarang, int harga, int stok) {
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
 
        // harga harus lebih dari 0
        if (harga > 0) {
            this.harga = harga;
        } else {
            System.out.println("Harga harus lebih dari 0, harga diset 1");
            this.harga = 1;
        }
 
        // stok awal tidak boleh negatif
        if (stok >= 0) {
            this.stok = stok;
        } else {
            System.out.println("Stok tidak boleh negatif, stok diset 0");
            this.stok = 0;
        }
    }
 
    // getter
    public String getKodeBarang() {
        return kodeBarang;
    }
 
    public String getNamaBarang() {
        return namaBarang;
    }
 
    public int getHarga() {
        return harga;
    }
 
    public int getStok() {
        return stok;
    }
 
    // menambah stok
    public boolean tambahStok(int jumlah) {
        if (jumlah > 0) {
            this.stok = this.stok + jumlah;
            return true;
        } else {
            return false;
        }
    }
 
    // mengurangi stok saat barang dijual
    public boolean jualBarang(int jumlah) {
        if (jumlah <= 0) {
            return false;
        } else if (jumlah > stok) {
            return false;
        } else {
            this.stok = this.stok - jumlah;
            return true;
        }
    }
 
    // menghitung total bayar, diskon 10% jika subtotal minimal 500.000
    public int hitungTotal(int jumlah) {
        int subtotal = harga * jumlah;
        int diskon = 0;
        if (subtotal >= 500000) {
            diskon = subtotal * 10 / 100;
        }
        return subtotal - diskon;
    }
    
}

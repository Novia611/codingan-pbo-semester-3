package projectmandiri;

public class menuroti {
    private String nama;
    private int harga;
 
    private static int jumlahMenu = 0;
 
    public menuroti(String nama, int harga) {
        setNama(nama);
        setHarga(harga);
        jumlahMenu++;
    }
 
    public static int getJumlahMenu() {
        return jumlahMenu;
    }
 
    public String getNama() {
        return this.nama;
    }
    public void setNama(String nama) {
        this.nama = nama;
    }
    public int getHarga() {
        return this.harga;
    }
    public void setHarga(int harga) {
        if (harga > 0) {
            this.harga = harga;
        } else {
            this.harga = 0;
        }
    }
    public String getDeskripsi() {
        return "Roti biasa";
    }
    
}

package projectmandiri;

public class rotimanis extends menuroti {
    private String isi;

    public rotimanis(String nama, int harga, String isi) {
        super(nama, harga);   
        this.isi = isi;
    }

    public String getIsi() {
        return this.isi;
    }
    public void setIsi(String isi) {
        this.isi = isi;
    }
    
}

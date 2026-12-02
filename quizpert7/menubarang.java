package quizpert7;

public class menubarang {
    private String kodebarang;
    private String namabarang;
    private int harga;
    private int stok;

    public menubarang(String kodebarang, String namabarang, int harga, int stok ) {
        this.kodebarang = kodebarang;
        this.namabarang = namabarang;
        this.harga      = harga;
        this.stok       = stok;
    }
    public String getKode() {
        return this.kodebarang;
    }
    public String getNama(){
        return this.namabarang;
    }
    public int getharga(){
        return this.harga;
    }
    public int getstok(){
        return this.stok;
    }
    public void setkode(String kodebarang) {
        this.kodebarang = kodebarang;
    }
    public void setnama(String namabarang){
        this.namabarang = namabarang;
    }
    public void setharga(int harga){
        this.harga = harga;
    }
    public void setstok(int stok){
        this.stok = stok;
    }
    
    
}

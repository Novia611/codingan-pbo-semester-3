package percobaanproject;

public class menuroti {
    private String nama;
    private int harga;
public menuroti(String nama,int harga){
    setNama(nama);
    setHarga(harga);
}
public String getNama(){
    return this.nama;
}
public void setNama(String nama){
    this.nama = nama;
}
public int getharga(){
    return this.harga;
}
public void setHarga(int harga){
    if(harga >=0){
        this.harga = harga;
    }else{
        this.harga = 0;
    }
}
}

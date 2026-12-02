package percobaanproject;

public class transaksiroti {
    private menuroti roti;
    private int jumlah;
    private int bayar;

public void setRoti (menuroti Roti){
    this.roti = roti;
}
public void setJumlah (int jumlah){
    if(jumlah > 0){
        this.jumlah = jumlah;
    }else{
        this.jumlah = 0;
    }
}
public void setBayar (int Bayar){
    if(bayar >= 0){
        this.bayar = bayar;
    }else{
        this.bayar = 0;
    }
}
public menuroti getRoti(){
    return this.roti;
}
public int getJumlah(){
    return this.jumlah;
}
public int getBayar(){
    return this.bayar;
}
public int getTotal(){
    return roti .getharga() * this.jumlah;
}
public int getDiskon(){
    if(this.jumlah >= 10){
        return getTotal() *10/100;
    }else{
        return 0;
    }
}
public int getTotalBayar(){
    return getTotal()
}
}

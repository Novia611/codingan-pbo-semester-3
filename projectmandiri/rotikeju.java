package projectmandiri;

public class rotikeju extends menuroti{
    private String jenisKeju;

    public rotikeju(String nama, int harga, String jenisKeju) {
        super(nama, harga);
        this.jenisKeju = jenisKeju;
    }

    public String getJenisKeju() {
        return this.jenisKeju;
    }
    public void setJenisKeju(String jenisKeju) {
        this.jenisKeju = jenisKeju;
    }
    
}

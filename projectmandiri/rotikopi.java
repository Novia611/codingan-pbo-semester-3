package projectmandiri;

public class rotikopi extends menuroti {
    private String levelKopi;

    public rotikopi(String nama, int harga, String levelKopi) {
        super(nama, harga);
        this.levelKopi = levelKopi;
    }

    public String getLevelKopi() {
        return this.levelKopi;
    }
    public void setLevelKopi(String levelKopi) {
        this.levelKopi = levelKopi;
    }

}

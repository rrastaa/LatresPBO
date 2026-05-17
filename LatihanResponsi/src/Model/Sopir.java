package Model;

public class Sopir {

    private int id;
    private String nama;
    private String noSim;
    private String noHp;

    public Sopir() {
    }

    public Sopir(String nama, String noSim, String noHp) {
        this.nama = nama;
        this.noSim = noSim;
        this.noHp = noHp;
    }

    public String getNama() {
        return nama;
    }

    public String getNoSim() {
        return noSim;
    }

    public String getNoHp() {
        return noHp;
    }
}

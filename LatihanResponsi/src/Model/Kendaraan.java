
package Model;

public class Kendaraan {

    private int id;
    private String platNomor;
    private String jenis;
    private String merk;

    public Kendaraan(){}

    public Kendaraan(String platNomor, String jenis, String merk){
        this.platNomor = platNomor;
        this.jenis = jenis;
        this.merk = merk;
    }

    public String getPlatNomor() {
        return platNomor;
    }

    public String getJenis() {
        return jenis;
    }

    public String getMerk() {
        return merk;
    }
}

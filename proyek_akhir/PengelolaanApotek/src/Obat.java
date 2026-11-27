public class Obat {
    private String kodeObat;
    private String namaObat;
    private double hargaObat;
    private int stokObat;
    private String jenisObat;

    public Obat(String kodeObat, String namaObat, double hargaObat,
                int stokObat, String jenisObat) {
        this.kodeObat = kodeObat;
        this.namaObat = namaObat;
        this.hargaObat = hargaObat;
        this.stokObat = stokObat;
        this.jenisObat = jenisObat;
    }

    public String getKodeObat() {
        return kodeObat;
    }

    public String getNamaObat() {
        return namaObat;
    }

    public double getHargaObat() {
        return hargaObat;
    }

    public int getStokObat() {
        return stokObat;
    }

    public void setStokObat(int stokObat) {
        this.stokObat = stokObat;
    }

    public String getJenisObat() {
        return jenisObat;
    }

    public double hitungNilaiStok() {
        return hargaObat * stokObat;
    }

    public boolean kurangiStok(int jumlah) {
        if (jumlah > 0 && jumlah <= stokObat) {
            stokObat -= jumlah;
            return true;
        }

        return false;
    }

    public void tampilkanInfo() {
        System.out.println("Kode       : " + kodeObat);
        System.out.println("Nama       : " + namaObat);
        System.out.println("Jenis      : " + jenisObat);
        System.out.println("Harga      : Rp" + hargaObat);
        System.out.println("Stok       : " + stokObat);
    }
}

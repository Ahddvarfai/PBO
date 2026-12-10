public class Obat {
    private String kode;
    private String nama;
    private double harga;
    private int stok;

    public Obat(String kode, String nama, double harga, int stok) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    public String getJenis() {
        return "Obat";
    }

    public void tampilkanData() {
        System.out.println(
            kode + " | " + nama + " | " + getJenis()
            + " | Rp" + harga + " | Stok: " + stok
        );
    }
}

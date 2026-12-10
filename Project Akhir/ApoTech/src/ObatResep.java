public class ObatResep extends Obat {
    public ObatResep(String kode, String nama, double harga, int stok) {
        super(kode, nama, harga, stok);
    }

    public String getJenis() {
        return "Obat Resep";
    }
}

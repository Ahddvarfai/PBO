public class ObatBebas extends Obat {
    public ObatBebas(String kode, String nama, double harga, int stok) {
        super(kode, nama, harga, stok);
    }

    public String getJenis() {
        return "Obat Bebas";
    }
}

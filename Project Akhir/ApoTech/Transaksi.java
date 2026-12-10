public class Transaksi {
    private String nomorTransaksi;
    private Konsumen konsumen;
    private Obat obat;
    private int jumlah;
    private double total;

    public Transaksi(String nomorTransaksi, Konsumen konsumen,
                     Obat obat, int jumlah) {
        this.nomorTransaksi = nomorTransaksi;
        this.konsumen = konsumen;
        this.obat = obat;
        this.jumlah = jumlah;
        this.total = obat.getHarga() * jumlah;
    }

    public boolean proses() {
        if (jumlah <= 0) {
            System.out.println("Jumlah pembelian harus lebih dari 0.");
            return false;
        }

        if (obat.getStok() < jumlah) {
            System.out.println("Stok obat tidak mencukupi.");
            return false;
        }

        obat.setStok(obat.getStok() - jumlah);
        cetakStruk();
        return true;
    }

    public void cetakStruk() {
        System.out.println("\n========== STRUK APO TECH ==========");
        System.out.println("Nomor Transaksi : " + nomorTransaksi);
        System.out.println("Nama Konsumen   : " + konsumen.getNama());
        System.out.println("Nomor Telepon   : " + konsumen.getNoTelepon());
        System.out.println("Nama Obat       : " + obat.getNama());
        System.out.println("Jumlah          : " + jumlah);
        System.out.println("Harga           : Rp" + obat.getHarga());
        System.out.println("Total           : Rp" + total);
        System.out.println("====================================");
        System.out.println("Terima kasih telah berbelanja.");
    }
}

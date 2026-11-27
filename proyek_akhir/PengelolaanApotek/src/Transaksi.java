public class Transaksi {

    public boolean prosesPembelian(Obat obat, int jumlah,
                                   double uangBayar) {

        if (jumlah <= 0) {
            System.out.println("Jumlah pembelian tidak valid.");
            return false;
        }

        if (jumlah > obat.getStokObat()) {
            System.out.println("Stok obat tidak mencukupi.");
            return false;
        }

        double totalHarga = obat.getHargaObat() * jumlah;

        if (uangBayar < totalHarga) {
            System.out.println("Uang pembayaran tidak mencukupi.");
            return false;
        }

        obat.kurangiStok(jumlah);

        System.out.println("\n===== STRUK PEMBELIAN =====");
        System.out.println("Nama Obat   : " + obat.getNamaObat());
        System.out.println("Jumlah      : " + jumlah);
        System.out.println("Total Harga : Rp" + totalHarga);
        System.out.println("Pembayaran  : Rp" + uangBayar);
        System.out.println("Kembalian   : Rp" + (uangBayar - totalHarga));
        System.out.println("===========================");

        return true;
    }
}

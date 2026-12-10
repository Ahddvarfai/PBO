public class callFarmessimpel {

    public static double hitungPembelian(double hargaObat, int jumlahObat) {
        double subtotal = hargaObat * jumlahObat;
        return subtotal;
    }

    public static void main(String[] args) {
        double hargaObat = 12000;
        int jumlahObat = 5;

        double totalPembelian = hitungPembelian(hargaObat, jumlahObat);

        System.out.println("=== STRUK PEMBELIAN APOTEK ===");
        System.out.println("Nama Obat: Paracetamol");
        System.out.println("Harga Satuan: Rp" + hargaObat);
        System.out.println("Jumlah Pembelian: " + jumlahObat);
        System.out.println("Total Pembayaran: Rp" + totalPembelian);
    }
}
public class Kasir extends Pengguna {
    public Kasir(String id, String nama) {
        super(id, nama);
    }

    public void tampilkanMenu() {
        System.out.println("\n=== MENU KASIR ===");
        System.out.println("1. Lihat Daftar Obat");
        System.out.println("2. Transaksi Penjualan");
        System.out.println("0. Kembali");
        System.out.print("Pilih: ");
    }
}

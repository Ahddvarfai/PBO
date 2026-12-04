public class Admin extends Pengguna {
    public Admin(String id, String nama) {
        super(id, nama);
    }

    public void tampilkanMenu() {
        System.out.println("\n=== MENU ADMIN ===");
        System.out.println("1. Tambah Obat");
        System.out.println("2. Lihat Daftar Obat");
        System.out.println("3. Tambah Stok Obat");
        System.out.println("0. Kembali");
        System.out.print("Pilih: ");
    }
}

public class Konsumen extends Pengguna {
    private String noTelepon;

    public Konsumen(String id, String nama, String noTelepon) {
        super(id, nama);
        this.noTelepon = noTelepon;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public void setNoTelepon(String noTelepon) {
        this.noTelepon = noTelepon;
    }

    public void tampilkanMenu() {
        System.out.println("\n=== MENU KONSUMEN ===");
        System.out.println("1. Lihat Daftar Obat");
        System.out.println("2. Beli Obat");
        System.out.println("0. Kembali");
        System.out.print("Pilih: ");
    }
}

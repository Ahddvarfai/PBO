public class A_typical_calling_sequence {

    public static void periksaObat() {
        System.out.println("Step 2: Memeriksa data obat");
        System.out.println("Data obat berhasil diperiksa");
    }

    public static void simpanObat() {
        System.out.println("Step 3: Menyimpan data obat");
        System.out.println("Obat berhasil ditambahkan");
    }

    public static void kelolaObat() {
        System.out.println("Step 1: Memulai pengelolaan obat");

        periksaObat();
        System.out.println("Kembali ke menu pengelolaan obat");

        simpanObat();
        System.out.println("Kembali ke menu pengelolaan obat");

        System.out.println("Pengelolaan obat selesai");
    }

    public static void main(String[] args) {
        System.out.println("=== SISTEM PENGELOLAAN APOTEK ===");

        kelolaObat();

        System.out.println("Kembali ke menu utama");
        System.out.println("Program selesai");
    }
}
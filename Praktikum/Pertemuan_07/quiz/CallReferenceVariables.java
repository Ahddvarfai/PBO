public class CallReferenceVariables {

    public static void tampilkanInformasi(String namaObat, String jenisObat) {
        String informasiNama = "Nama Obat: " + namaObat;
        String informasiJenis = "Jenis Obat: " + jenisObat;

        System.out.println(informasiNama);
        System.out.println(informasiJenis);
    }

    public static void main(String[] args) {
        String obat = new String("Amoxicillin");
        String kategori = new String("Obat Resep");

        System.out.println("=== INFORMASI OBAT APOTEK ===");

        tampilkanInformasi(obat, kategori);
    }
}
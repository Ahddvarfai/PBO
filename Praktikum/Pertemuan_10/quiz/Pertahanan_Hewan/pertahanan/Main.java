package pertahanan;

public class Main {

    private static class Hewan {
        private final String nama;
        private final int umur;
        private final String jenisKelamin;
        private final String habitat;
        private final String mekanismePertahanan;

        private Hewan(String nama, int umur, String jenisKelamin,
                String habitat, String mekanismePertahanan) {
            this.nama = nama;
            this.umur = umur;
            this.jenisKelamin = jenisKelamin;
            this.habitat = habitat;
            this.mekanismePertahanan = mekanismePertahanan;
        }

        private void tampilkanData() {
            System.out.println("Nama                  : " + nama);
            System.out.println("Umur                  : " + umur + " tahun");
            System.out.println("Jenis Kelamin         : " + jenisKelamin);
            System.out.println("Habitat               : " + habitat);
        }

        private void bertahan() {
            System.out.println("Mekanisme Pertahanan  : " + mekanismePertahanan);
        }
    }

    private static Hewan buatHewan(String nama, int umur, String jenisKelamin,
            String habitat, String mekanismePertahanan) {
        return new Hewan(nama, umur, jenisKelamin, habitat, mekanismePertahanan);
    }

    private static final java.util.Scanner input = new java.util.Scanner(System.in);

    public static void main(String[] args) {

        Hewan[] daftarHewan = new Hewan[5];

        System.out.println("==========================================");
        System.out.println("       SISTEM PERTAHANAN DIRI HEWAN");
        System.out.println("==========================================");

        for (int i = 0; i < daftarHewan.length; i++) {

            System.out.println("\nDATA HEWAN KE-" + (i + 1));
            System.out.println("------------------------------------------");
            System.out.println("Pilih Jenis Hewan:");
            System.out.println("1. Landak");
            System.out.println("2. Echidna");
            System.out.println("3. Kura-kura Darat");
            System.out.println("4. Penyu");

            int pilihan = bacaAngka("Pilihan: ", 1, 4);

            String nama;
            String habitat;

            switch (pilihan) {
                case 1:
                    nama = "Landak";
                    habitat = "Darat";
                    break;
                case 2:
                    nama = "Echidna";
                    habitat = "Darat";
                    break;
                case 3:
                    nama = "Kura-kura Darat";
                    habitat = "Darat";
                    break;
                default:
                    nama = "Penyu";
                    habitat = "Laut";
                    break;
            }

            int umur = bacaAngka("Umur Hewan (tahun): ", 1, Integer.MAX_VALUE);

            System.out.println("Pilih Jenis Kelamin:");
            System.out.println("1. Jantan");
            System.out.println("2. Betina");

            int pilihanKelamin = bacaAngka("Pilihan: ", 1, 2);

            String jenisKelamin = pilihanKelamin == 1 ? "Jantan" : "Betina";

            if (pilihan == 1 || pilihan == 2) {
                daftarHewan[i] = buatHewan(
                        nama, umur, jenisKelamin, habitat, "Duri"
                );
            } else {
                daftarHewan[i] = buatHewan(
                        nama, umur, jenisKelamin, habitat, "Tempurung"
                );
            }

            System.out.println("\nData hewan berhasil disimpan!");
            System.out.println("Nama                  : " + nama);
            System.out.println("Habitat               : " + habitat);
            System.out.println("Mekanisme Pertahanan  : "
                    + (pilihan <= 2 ? "Duri" : "Tempurung"));
        }

        System.out.println("\n==========================================");
        System.out.println("             HASIL DATA HEWAN");
        System.out.println("==========================================");

        for (int i = 0; i < daftarHewan.length; i++) {
            System.out.println("\nData Hewan Ke-" + (i + 1));
            System.out.println("------------------------------------------");

            daftarHewan[i].tampilkanData();
            daftarHewan[i].bertahan();
        }

        System.out.println("\n==========================================");
        System.out.println("              PROGRAM SELESAI");
        System.out.println("==========================================");

        input.close();
    }

    private static int bacaAngka(String pesan, int minimum, int maksimum) {

        while (true) {
            System.out.print(pesan);
            String teks = input.nextLine().trim();

            try {
                int angka = Integer.parseInt(teks);

                if (angka >= minimum && angka <= maksimum) {
                    return angka;
                }

                System.out.println("Masukkan angka antara "
                        + minimum + " sampai " + maksimum + "!");

            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka yang valid!");
            }
        }
    }
}

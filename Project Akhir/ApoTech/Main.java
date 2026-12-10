import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);

    static Obat[] daftarObat = new Obat[100];
    static int jumlahObat = 0;
    static int nomorTransaksi = 1;

    static Admin admin = new Admin("A001", "Administrator");
    static Kasir kasir = new Kasir("K001", "Kasir Apotek");

    public static void main(String[] args) {
        tambahDataAwal();

        int pilihan;

        do {
            System.out.println("\n================================");
            System.out.println("       APOTECH - SISTEM APOTEK");
            System.out.println("================================");
            System.out.println("1. Admin");
            System.out.println("2. Kasir");
            System.out.println("3. Konsumen");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = bacaInt();

            switch (pilihan) {
                case 1:
                    menuAdmin();
                    break;
                case 2:
                    menuKasir();
                    break;
                case 3:
                    menuKonsumen();
                    break;
                case 0:
                    System.out.println("Terima kasih telah menggunakan ApoTech.");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        } while (pilihan != 0);
    }

    static void tambahDataAwal() {
        daftarObat[jumlahObat++] =
            new ObatBebas("OB001", "Paracetamol", 5000, 50);

        daftarObat[jumlahObat++] =
            new ObatBebas("OB002", "Vitamin C", 10000, 30);

        daftarObat[jumlahObat++] =
            new ObatResep("OB003", "Amoxicillin", 15000, 20);
    }

    static void menuAdmin() {
        int pilihan;

        do {
            admin.tampilkanMenu();
            pilihan = bacaInt();

            switch (pilihan) {
                case 1:
                    tambahObat();
                    break;
                case 2:
                    tampilkanObat();
                    break;
                case 3:
                    tambahStok();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        } while (pilihan != 0);
    }

    static void menuKasir() {
        int pilihan;

        do {
            kasir.tampilkanMenu();
            pilihan = bacaInt();

            switch (pilihan) {
                case 1:
                    tampilkanObat();
                    break;
                case 2:
                    lakukanTransaksi();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        } while (pilihan != 0);
    }

    static void menuKonsumen() {
        System.out.println("\n=== DATA KONSUMEN ===");
        System.out.print("Masukkan ID: ");
        String id = input.nextLine();

        System.out.print("Masukkan nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan nomor telepon: ");
        String telepon = input.nextLine();

        Konsumen konsumen = new Konsumen(id, nama, telepon);

        int pilihan;

        do {
            konsumen.tampilkanMenu();
            pilihan = bacaInt();

            switch (pilihan) {
                case 1:
                    tampilkanObat();
                    break;
                case 2:
                    lakukanTransaksi(konsumen);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        } while (pilihan != 0);
    }

    static void tambahObat() {
        if (jumlahObat >= daftarObat.length) {
            System.out.println("Kapasitas daftar obat penuh.");
            return;
        }

        System.out.println("\n=== TAMBAH OBAT ===");
        System.out.print("Kode obat: ");
        String kode = input.nextLine();

        System.out.print("Nama obat: ");
        String nama = input.nextLine();

        System.out.print("Harga obat: ");
        double harga = bacaDouble();

        System.out.print("Stok obat: ");
        int stok = bacaInt();

        System.out.println("Jenis obat:");
        System.out.println("1. Obat Bebas");
        System.out.println("2. Obat Resep");
        System.out.print("Pilih: ");
        int jenis = bacaInt();

        if (jenis == 1) {
            daftarObat[jumlahObat++] =
                new ObatBebas(kode, nama, harga, stok);
        } else if (jenis == 2) {
            daftarObat[jumlahObat++] =
                new ObatResep(kode, nama, harga, stok);
        } else {
            System.out.println("Jenis obat tidak tersedia.");
            return;
        }

        System.out.println("Obat berhasil ditambahkan.");
    }

    static void tampilkanObat() {
        System.out.println("\n========== DAFTAR OBAT ==========");

        if (jumlahObat == 0) {
            System.out.println("Belum ada data obat.");
            return;
        }

        for (int i = 0; i < jumlahObat; i++) {
            daftarObat[i].tampilkanData();
        }
    }

    static void tambahStok() {
        tampilkanObat();

        System.out.print("\nMasukkan kode obat: ");
        String kode = input.nextLine();

        Obat obat = cariObat(kode);

        if (obat == null) {
            System.out.println("Obat tidak ditemukan.");
            return;
        }

        System.out.print("Jumlah stok tambahan: ");
        int tambahan = bacaInt();

        if (tambahan <= 0) {
            System.out.println("Jumlah harus lebih dari 0.");
            return;
        }

        obat.setStok(obat.getStok() + tambahan);
        System.out.println("Stok berhasil ditambahkan.");
    }

    static void lakukanTransaksi() {
        System.out.println("\n=== DATA KONSUMEN ===");
        System.out.print("ID konsumen: ");
        String id = input.nextLine();

        System.out.print("Nama konsumen: ");
        String nama = input.nextLine();

        System.out.print("Nomor telepon: ");
        String telepon = input.nextLine();

        Konsumen konsumen = new Konsumen(id, nama, telepon);
        lakukanTransaksi(konsumen);
    }

    static void lakukanTransaksi(Konsumen konsumen) {
        tampilkanObat();

        System.out.print("\nMasukkan kode obat yang dibeli: ");
        String kode = input.nextLine();

        Obat obat = cariObat(kode);

        if (obat == null) {
            System.out.println("Obat tidak ditemukan.");
            return;
        }

        System.out.print("Jumlah pembelian: ");
        int jumlah = bacaInt();

        String nomor = "TRX" + nomorTransaksi;

        Transaksi transaksi =
            new Transaksi(nomor, konsumen, obat, jumlah);

        if (transaksi.proses()) {
            nomorTransaksi++;
        }
    }

    static Obat cariObat(String kode) {
        for (int i = 0; i < jumlahObat; i++) {
            if (daftarObat[i].getKode().equalsIgnoreCase(kode)) {
                return daftarObat[i];
            }
        }

        return null;
    }

    static int bacaInt() {
        while (true) {
            try {
                int nilai = Integer.parseInt(input.nextLine());
                return nilai;
            } catch (NumberFormatException e) {
                System.out.print("Masukkan angka yang benar: ");
            }
        }
    }

    static double bacaDouble() {
        while (true) {
            try {
                double nilai = Double.parseDouble(input.nextLine());
                return nilai;
            } catch (NumberFormatException e) {
                System.out.print("Masukkan angka yang benar: ");
            }
        }
    }
}

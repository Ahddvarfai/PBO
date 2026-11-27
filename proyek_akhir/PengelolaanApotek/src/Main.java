import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);
    static ArrayList<Obat> daftarObat = new ArrayList<>();

    public static void main(String[] args) {

        int pilihan;

        do {
            tampilkanMenu();

            System.out.print("Pilih menu: ");
            pilihan = bacaAngka();

            switch (pilihan) {
                case 1:
                    tambahObat();
                    break;
                case 2:
                    tampilkanSemuaObat();
                    break;
                case 3:
                    transaksiPembelian();
                    break;
                case 4:
                    hitungPersediaan();
                    break;
                case 5:
                    cekStokMenipis();
                    break;
                case 0:
                    System.out.println("Program selesai. Terima kasih.");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 0);
    }

    public static void tampilkanMenu() {
        System.out.println("\n===== SISTEM PENGELOLAAN APOTEK =====");
        System.out.println("1. Tambah Obat");
        System.out.println("2. Tampilkan Daftar Obat");
        System.out.println("3. Transaksi Pembelian");
        System.out.println("4. Hitung Nilai Persediaan");
        System.out.println("5. Cek Stok Menipis");
        System.out.println("0. Keluar");
        System.out.println("=====================================");
    }

    public static int bacaAngka() {
        while (true) {
            try {
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Masukkan angka yang benar: ");
            }
        }
    }

    public static double bacaHarga() {
        while (true) {
            try {
                return Double.parseDouble(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Masukkan harga yang benar: ");
            }
        }
    }

    public static void tambahObat() {
        System.out.println("\n===== TAMBAH OBAT =====");

        System.out.print("Kode obat: ");
        String kode = input.nextLine();

        if (cariDataObat(kode) != null) {
            System.out.println("Kode obat sudah digunakan.");
            return;
        }

        System.out.print("Nama obat: ");
        String nama = input.nextLine();

        System.out.println("Jenis obat:");
        System.out.println("1. Obat Bebas");
        System.out.println("2. Obat Resep");
        System.out.print("Pilih jenis: ");

        int jenis = bacaAngka();

        if (jenis != 1 && jenis != 2) {
            System.out.println("Jenis obat tidak tersedia.");
            return;
        }

        System.out.print("Harga obat: Rp");
        double harga = bacaHarga();

        System.out.print("Stok obat: ");
        int stok = bacaAngka();

        if (harga < 0 || stok < 0) {
            System.out.println("Harga dan stok tidak boleh negatif.");
            return;
        }

        if (jenis == 1) {
            daftarObat.add(new ObatBebas(kode, nama, harga, stok));
        } else {
            daftarObat.add(new ObatResep(kode, nama, harga, stok));
        }

        System.out.println("Obat berhasil ditambahkan.");
    }

    public static void tampilkanSemuaObat() {
        System.out.println("\n===== DAFTAR OBAT =====");

        if (daftarObat.isEmpty()) {
            System.out.println("Belum ada data obat.");
            return;
        }

        for (Obat obat : daftarObat) {
            System.out.println("-----------------------");
            obat.tampilkanInfo();
        }
    }

    public static Obat cariDataObat(String kode) {
        for (Obat obat : daftarObat) {
            if (obat.getKodeObat().equalsIgnoreCase(kode)) {
                return obat;
            }
        }

        return null;
    }

    public static void transaksiPembelian() {
        System.out.println("\n===== TRANSAKSI PEMBELIAN =====");

        System.out.print("Masukkan kode obat: ");
        String kode = input.nextLine();

        Obat obat = cariDataObat(kode);

        if (obat == null) {
            System.out.println("Obat tidak ditemukan.");
            return;
        }

        System.out.println("Nama obat: " + obat.getNamaObat());
        System.out.println("Harga: Rp" + obat.getHargaObat());
        System.out.println("Stok tersedia: " + obat.getStokObat());

        System.out.print("Jumlah pembelian: ");
        int jumlah = bacaAngka();

        System.out.print("Uang pembayaran: Rp");
        double pembayaran = bacaHarga();

        Transaksi transaksi = new Transaksi();
        transaksi.prosesPembelian(obat, jumlah, pembayaran);
    }

    public static void hitungPersediaan() {
        double total = 0;

        for (Obat obat : daftarObat) {
            total += obat.hitungNilaiStok();
        }

        System.out.println("\n===== NILAI PERSEDIAAN =====");
        System.out.println("Total nilai persediaan: Rp" + total);
    }

    public static void cekStokMenipis() {
        System.out.println("\n===== STOK MENIPIS =====");

        boolean ditemukan = false;

        for (Obat obat : daftarObat) {
            if (obat.getStokObat() <= 5) {
                obat.tampilkanInfo();
                System.out.println("-----------------------");
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Tidak ada obat dengan stok menipis.");
        }
    }
}

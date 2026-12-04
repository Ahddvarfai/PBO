package Pertemuan_04.quiz;

import java.util.Scanner;

public class OperasiAritmatika {

    // Method penjumlahan
    public static double jumlah(double a, double b) {
        return a + b;
    }

    // Method pengurangan
    public static double kurang(double a, double b) {
        return a - b;
    }

    // Method perkalian
    public static double kali(double a, double b) {
        return a * b;
    }

    // Method pembagian
    public static double bagi(double a, double b) {
        return a / b;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== MENU OPERASI ARITMATIKA ===");
        System.out.println("1. Penjumlahan");
        System.out.println("2. Pengurangan");
        System.out.println("3. Perkalian");
        System.out.println("4. Pembagian");

        System.out.print("Pilih operasi (1-4): ");
        int pilihan = input.nextInt();

        System.out.print("Masukkan bilangan pertama: ");
        double a = input.nextDouble();

        System.out.print("Masukkan bilangan kedua: ");
        double b = input.nextDouble();

        switch (pilihan) {
            case 1:
                System.out.println("Hasil penjumlahan: " + jumlah(a, b));
                break;

            case 2:
                System.out.println("Hasil pengurangan: " + kurang(a, b));
                break;

            case 3:
                System.out.println("Hasil perkalian: " + kali(a, b));
                break;

            case 4:
                if (b != 0) {
                    System.out.println("Hasil pembagian: " + bagi(a, b));
                } else {
                    System.out.println("Error: Bilangan tidak dapat dibagi dengan nol.");
                }
                break;

            default:
                System.out.println("Pilihan tidak valid.");
        }

        input.close();
    }
}
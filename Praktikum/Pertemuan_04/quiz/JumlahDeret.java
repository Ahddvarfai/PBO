package Pertemuan_04.quiz;

import java.util.Scanner;

public class JumlahDeret {

    // Method rekursif untuk menghitung jumlah deret
    public static int jumlahDeret(int n) {

        // Kondisi dasar (base case)
        if (n <= 0) {
            return 0;
        }

        // Pemanggilan method secara rekursif
        return n + jumlahDeret(n - 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai n: ");
        int n = input.nextInt();

        int hasil = jumlahDeret(n);

        System.out.println("Jumlah deret dari 1 sampai " + n + " = " + hasil);

        input.close();
    }
}
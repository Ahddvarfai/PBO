package Pertemuan_04.quiz;

import java.util.Scanner;

public class SapaMahasiswa {

    // Method dengan parameter nama
    public static void sapa(String nama) {
        System.out.println("Halo, nama saya " + nama + ".");
        System.out.println("Salam kenal semuanya!");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama mahasiswa: ");
        String nama = input.nextLine();

        // Memanggil method sapa()
        sapa(nama);

        input.close();
    }
}
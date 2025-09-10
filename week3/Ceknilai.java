package week3;

import java.util.Scanner;

public class Ceknilai {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan nilai (0-100): ");
        int nilai = scanner.nextInt();

        if (nilai < 0 || nilai > 100) {
            System.out.println("Nilai tidak valid!");
            return;
        }

        if (nilai < 60) {
            System.out.println("Tidak lulus");
        } else {
            System.out.println("Lulus");
        }

        String kategori;
        if (nilai >= 85 && nilai <= 100) {
            kategori = "A";
        } else if (nilai >= 70 && nilai <= 84) {
            kategori = "B";
        } else if (nilai >= 60 && nilai <= 69) {
            kategori = "C";
        } else if (nilai >= 50 && nilai <= 59) {
            kategori = "D";
        } else if (nilai >= 0 && nilai <= 49) {
            kategori = "E";
        } else {
            kategori = "Tidak ada kategori";
        }

        System.out.println("Kategori nilai: " + kategori);
    }
}

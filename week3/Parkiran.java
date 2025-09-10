package week3;

import java.util.Scanner;

public class Parkiran {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan jumlah hari parkir: ");
        int jumlahHari = scanner.nextInt();

        System.out.print("Masukkan jenis kendaraan (motor/mobil): ");
        String jenis = scanner.next().toLowerCase();

        int biayaPerHari = 0;
        if (jenis.equals("motor")) {
            biayaPerHari = 2000;
        } else if (jenis.equals("mobil")) {
            biayaPerHari = 5000;
        } else {
            System.out.println("Jenis kendaraan tidak valid.");
            return;
        }

        int totalBiaya = biayaPerHari * jumlahHari;
        System.out.println("\nTotal biaya parkir selama " + jumlahHari + " hari: " + totalBiaya);
    }
}

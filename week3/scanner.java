package week3;

import java.util.Scanner;

public class scanner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Tambah");
            System.out.println("2. Kurang");
            System.out.println("3. Kali");
            System.out.println("4. Bagi");
            System.out.println("5. Cek Nilai");
            System.out.print("Masukan pilihan: ");
            int pilihan = scanner.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukan Angka Pertama: ");
                    int angka1 = scanner.nextInt();
                    System.out.print("Masukan Angka Kedua: ");
                    int angka2 = scanner.nextInt();
                    prosesTambah(angka1, angka2);
                    break;
                case 2:
                    System.out.print("Masukan Angka Pertama: ");
                    angka1 = scanner.nextInt();
                    System.out.print("Masukan Angka Kedua: ");
                    angka2 = scanner.nextInt();
                    prosesKurang(angka1, angka2);
                    break;
                case 3:
                    System.out.print("Masukan Angka Pertama: ");
                    angka1 = scanner.nextInt();
                    System.out.print("Masukan Angka Kedua: ");
                    angka2 = scanner.nextInt();
                    prosesKali(angka1, angka2);
                    break;
                case 4:
                    System.out.print("Masukan Angka Pertama: ");
                    angka1 = scanner.nextInt();
                    System.out.print("Masukan Angka Kedua: ");
                    angka2 = scanner.nextInt();
                    prosesBagi(angka1, angka2);
                    break;
                case 5:
                    cekNilai(scanner);
                    break;
                default:
                    return;
            }
        }
    }

    public static void prosesTambah(int a, int b) {
        int hasil = tambah(a, b);
        System.out.println("Hasil Tambah: " + hasil);
    }

    public static void prosesKurang(int a, int b) {
        int hasil = kurang(a, b);
        System.out.println("Hasil Kurang: " + hasil);
    }

    public static void prosesKali(int a, int b) {
        int hasil = kali(a, b);
        System.out.println("Hasil Kali: " + hasil);
    }

    public static void prosesBagi(int a, int b) {
        double hasil = bagi(a, b);
        System.out.println("Hasil Bagi: " + hasil);
    }

    public static int tambah(int a, int b) {
        return a + b;
    }

    public static int kurang(int a, int b) {
        return a - b;
    }

    public static int kali(int a, int b) {
        return a * b;
    }

    public static double bagi(int a, int b) {
        if (b == 0) {
            System.out.println("Pembagian dengan nol tidak diperbolehkan.");
            return 0;
        }
        return (double) a / b;
    }

    
    public static void cekNilai(Scanner scanner) {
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
        } else if (nilai >= 60 && nilai <= 63) {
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

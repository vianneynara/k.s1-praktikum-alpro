package Modul7_DoWhile;

import java.util.Scanner;

public class Praktikum1 {
    public void praktikumNo7DoWhile() {
        int jumlahMangga, beratMangga, buahBiasa = 0, buahBagus = 0, buahUnggul = 0;
        Scanner in = new Scanner(System.in);

        do {
            System.out.print("Berapa banyak mangga: ");
            jumlahMangga = in.nextInt(); // jml mangga adalah 3
            if (jumlahMangga < 1) System.out.println("Masukkan anda salah, harap masukan banyak yang benar!");
        } while (jumlahMangga < 1);

        int i = 0;
        while (i < jumlahMangga) {
            do { // mengecek apakah berat mangga
                System.out.print("Masukkan berat mangga ke-" + (i+1) + ": ");
                beratMangga = in.nextInt();
                if (beratMangga < 1) System.out.println("Masukkan anda salah, harap masukan berat yang benar!");
            } while (beratMangga < 1);

            if (beratMangga < 500) {
                System.out.println("Kualitas Biasa");
                buahBiasa += 1;
            }
            else if (beratMangga <= 750) {
                System.out.println("Kualitas Bagus");
                buahBagus += 1;
            }
            else {
                System.out.println("Kualitas Unggul");
                buahUnggul += 1;
            }
            i++;
        }
        System.out.printf(
                "Biasa\t\t: %s\nBagus\t\t: %s\nUnggul\t\t: %s\n",
                buahBiasa, buahBagus, buahUnggul
        );

    }
    public void praktikumNo7ForLoop() {
        int jumlahMangga, beratMangga, buahBiasa = 0, buahBagus = 0, buahUnggul = 0;
        Scanner in = new Scanner(System.in);

        do {
            System.out.print("Berapa banyak mangga: ");
            jumlahMangga = in.nextInt(); // jml mangga adalah 3
            if (jumlahMangga < 1) System.out.println("Masukkan anda salah, harap masukan banyak yang benar!");
        } while (jumlahMangga < 1);

        for (int i = 0; i < jumlahMangga; i++) {
            do { // mengecek apakah berat mangga
                System.out.print("Masukkan berat mangga ke-" + (i+1) + ": ");
                beratMangga = in.nextInt();
                if (beratMangga < 1) System.out.println("Masukkan anda salah, harap masukan berat yang benar!");
            } while (beratMangga < 1);

            if (beratMangga < 500) {
                System.out.println("Kualitas Biasa");
                buahBiasa += 1;
            }
            else if (beratMangga <= 750) {
                System.out.println("Kualitas Bagus");
                buahBagus += 1;
            }
            else {
                System.out.println("Kualitas Unggul");
                buahUnggul += 1;
            }
        }
        System.out.println("==============================");
        System.out.printf(
                "Biasa\t\t: %s\nBagus\t\t: %s\nUnggul\t\t: %s\n",
                buahBiasa, buahBagus, buahUnggul
        );
    }
    public static void main(String[] args) {
        new Praktikum1().praktikumNo7ForLoop();
    }
}

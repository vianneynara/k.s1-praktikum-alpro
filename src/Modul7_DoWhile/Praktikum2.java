package Modul7_DoWhile;

import java.util.Scanner;

public class Praktikum2 {
    public Praktikum2() {
        System.out.println("PROGRAM MENGHITUNG FIBONACCI\n");
        int i = 0, N, a = 0, b = 1, bTemp;
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan banyak fibonacci: "); N = in.nextInt();
        do {
            if (a < 0) { // menangkap nilai minus karena melampaui batas tipe data
                System.out.print(", dan Melampaui batas int (10^10).");
                break;
            }
            else if (a != 0) System.out.print(", "+ a);
            else System.out.print(a);

            bTemp = a + b;
            a = b;
            b = bTemp;
            i++;
        } while (i < N);
    }
    public static void main(String[] args) {
        new Praktikum2();
    }
}

package Modul7_DoWhile;

import java.util.Scanner;

public class Praktikum2ForLoop {
    public static void main(String[] args) {
        System.out.println("PROGRAM MENGHITUNG FIBONACCI\n");
        int N, a = 0, b = 1, bTemp;
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan banyak fibonacci: ");
        N = in.nextInt();
        for (int i = 0; i < N; i++) {
            if (a < 0) { // menangkap nilai minus karena melampaui batas tipe data
                System.out.print(", dan Melampaui batas int (10^10).");
                break;
            }
            else if (a != 0) System.out.print(", " + a);
            else System.out.print(a);

            bTemp = a + b;
            a = b;
            b = bTemp;
        }
    }
}

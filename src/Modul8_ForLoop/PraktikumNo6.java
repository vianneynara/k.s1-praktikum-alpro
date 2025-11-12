package Modul8_ForLoop;

import java.util.Scanner;

public class PraktikumNo6 {
    public static void main(String[] args) {
        System.out.println("PROGRAM MENGHITUNG FIBONACCI\n");
        int banyakDeret, a = 1, b = 1, bTemp;
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan banyak fibonacci: ");
        banyakDeret = in.nextInt();
        for (int i = 0; i <= banyakDeret; i++) {
            if (a < 0) { // menangkap nilai minus karena melampaui batas tipe data
                System.out.print(", dan Melampaui batas int (10^10).");
                break;
            }
            else {
                if (i != 0) System.out.print(", ");
                System.out.print(a);
            }

            bTemp = a + b;
            a = b;
            b = bTemp;
        }
    }
}

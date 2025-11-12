package Modul8_ForLoop;

import java.util.Scanner;

public class PraktikumNo7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double x1, x2, y, tempHolder;
        int nilaiA, nilaiB, nilaiC;
        System.out.println("Masukkan koefisien a, b, dan c");
        System.out.print("\tnilai a: "); nilaiA = in.nextInt();
        System.out.print("\tnilai b: "); nilaiB = in.nextInt();
        System.out.print("\tnilai c: "); nilaiC = in.nextInt();

        double diskriminan = (nilaiB * nilaiB) - 4 * nilaiA * nilaiC;
        if (diskriminan > 0) {
            x1 = (-(nilaiB) + Math.sqrt(diskriminan)) / (2 * nilaiA);
            x2 = (-(nilaiB) - Math.sqrt(diskriminan)) / (2 * nilaiA);
            if (x1 > x2) {
                tempHolder = x1;
                x1 = x2;
                x2 = tempHolder;
            }

            System.out.println();
            System.out.println("--------------------------------------------------------");
            System.out.println("\tx\t\t\t\t\t\ty = ...x^2 + ...x + ...");
            System.out.println("--------------------------------------------------------");

            for (double x = x1; x <= x2; x += 0.25) {
                y = nilaiA * Math.pow(x, 2) + nilaiB * x + nilaiC;
                System.out.println("\t" + x + "\t\t" + y);
            }

            System.out.println("--------------------------------------------------------");
        }
        else System.out.println("Akar x1,2 adalah imajiner.");

    }
}

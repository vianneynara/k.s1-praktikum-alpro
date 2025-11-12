package Modul4_IfElse;

import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a, b, c;
        double diskriminan;

        System.out.println("Penggambaran persamaan: ax^2 + bx * c\n");
        // memasukkan nilai a, b, dan c dari input keyboard
        System.out.print("Masukkan nilai a: ");
        a = input.nextInt();
        System.out.print("Masukkan nilai b: ");
        b = input.nextInt();
        System.out.print("Masukkan nilai c: ");
        c = input.nextInt();

        diskriminan = b * b - (4 * a * c); // menghitung nilai diskriminan

        if (diskriminan > 0) {
            System.out.println("Memiliki dua akar berbeda real.");
        } else if (diskriminan == 0) {
            System.out.println("Memiliki dua akar kembar real.");
        } else {
            System.out.println("Memiliki dua akar imajiner, tidak punya akar rasional.\n");
        }
    }
}

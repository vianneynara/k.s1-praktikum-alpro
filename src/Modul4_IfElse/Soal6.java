package Modul4_IfElse;

import java.util.Scanner;

public class Soal6 {
    public static void main(String[] args) {
        int uts1, uts2, uas;
        double nilaiFinal;
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nilai UTS 1 : ");
        uts1 = in.nextInt();
        System.out.print("Masukkan nilai UTS 2 : ");
        uts2 = in.nextInt();
        System.out.print("Masukkan nilai UAS   : ");
        uas = in.nextInt();

        nilaiFinal = 0.3 * uts1 + 0.3 * uts2 + 0.4 * uas;

        if (80 <= nilaiFinal) {
            System.out.println("Anda mendapatkan nilai A.");
        } else if (65 <= nilaiFinal) {
            System.out.println("Anda mendapatkan nilai B.");
        } else if (55 <= nilaiFinal) {
            System.out.println("Anda mendapatkan nilai C.");
        } else if (50 <= nilaiFinal) {
            System.out.println("Anda mendapatkan nilai D.");
        } else {
            System.out.println("Anda mendapatkan nilai E.");
        }
    }
}

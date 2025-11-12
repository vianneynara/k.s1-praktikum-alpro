package Modul4_IfElse.O;

import java.util.Scanner;

public class NilaiTidakBolehMinus {
    public static void main(String[] args) {
        int nilai;
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nilai: ");
        nilai = in.nextInt();

        if (nilai < 0) {
            System.out.println("Nilai tidak boleh negatif");
        } else {
            if (85 <= nilai) {
                System.out.println("Anda mendapatkan nilai A.");
            } else if (70<= nilai) {
                System.out.println("Anda mendapatkan nilai B.");
            } else if (55 <= nilai) {
                System.out.println("Anda mendapatkan nilai C.");
            } else if (35 <= nilai) {
                System.out.println("Anda mendapatkan nilai D.");
            } else {
                System.out.println("Anda mendapatkan nilai E.");
            }
        }
    }
}

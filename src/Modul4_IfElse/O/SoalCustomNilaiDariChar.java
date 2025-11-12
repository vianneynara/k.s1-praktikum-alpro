package Modul4_IfElse.O;

import java.util.Scanner;

public class SoalCustomNilaiDariChar {
    public static void main(String[] args) {
        char nilaiChar;
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nilai dalam alfabet (A/B/C/D/E) : ");
        nilaiChar = in.next().charAt(0);

        if (!Character.isAlphabetic(nilaiChar)) {
            System.out.println("Masukkan hanya nilai alfabet.");
        } else {
            nilaiChar = Character.toLowerCase(nilaiChar);

            if (nilaiChar == 'a') {
                System.out.println("SEMPURNA.");
            } else if (nilaiChar == 'b') {
                System.out.println("Bagus.");
            } else if (nilaiChar == 'c') {
                System.out.println("Cukup.");
            } else if (nilaiChar == 'd') {
                System.out.println("Wajib ulang.");
            } else if (nilaiChar == 'e') {
                System.out.println("No comment.");
            } else {
                System.out.println("Masukkan hanya nilai alfabet A/B/C/D/E.");
            }
        }
    }
}

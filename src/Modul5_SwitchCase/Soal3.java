package Modul5_SwitchCase;

import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        byte month;
        String monthString;
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan angka bulan  : ");
        month = in.nextByte();

        switch (month) {
            case 1, 3, 5, 7, 8, 10, 12:
                monthString = "Bulan ke-" + month + " memiliki 31 hari.";
                break;
            case 2:
                monthString = "Bulan ke-" + month + " memiliki 28 atau 29 hari.";
                break;
            case 4, 6, 9, 11:
                monthString = "Bulan ke-" + month + " memiliki 30 hari.";
                break;
            default:
                monthString = "Nomor bulan tidak valid.";
                break;
        }
        System.out.println(monthString);
    }
}

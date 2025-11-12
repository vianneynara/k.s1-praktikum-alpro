package Modul4_IfElse.O;

import java.util.Scanner;

public class SoalTopikIVNo2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan sebuah nilai: ");
        int nilai = input.nextInt();

        if (nilai == 0) { // mengecek apakah nilai netral
            System.out.println("Nilai ini bersifat netral.");
        } else {
            if (nilai % 2 == 0) {
                System.out.println("Nilai ini bersifat genap.");
            } else {
                System.out.println("Nilai ini bersifat ganjil.");
            }
        }
    }
}

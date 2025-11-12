package Modul4_IfElse;

import java.util.Scanner;

public class Soal4 {
    public static void main(String[] args) {
        int tinggiBadan, beratBadan;
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan tinggi badan anda : ");
        tinggiBadan = in.nextInt();
        System.out.print("Masukkan berat badan anda  : ");
        beratBadan = in.nextInt();

        if ((tinggiBadan - beratBadan) < 90) {
            System.out.println("Anda terlalu gemuk.");
        } else if ((tinggiBadan - beratBadan) > 110) {
            System.out.println("Anda terlalu kurus.");
        } else {
            System.out.println("Berat badan anda sudah ideal.");
        }
    }
}

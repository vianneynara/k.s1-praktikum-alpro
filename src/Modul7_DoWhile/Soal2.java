package Modul7_DoWhile;

import java.util.Scanner;

public class Soal2 {
    public Soal2() {
        Scanner in = new Scanner(System.in);
        int N; // N adalah banyak data
        double sigmaX = 0.0; // sigma Xi
        double rerataX;

        System.out.print("Masukkan banyak untuk dijumlahkan (bil. bulat)? ");
        N = in.nextInt();

        // menghitung sigma
        int i = 1;
        do {sigmaX += i; i++;} while (i <= N);
        System.out.println("Sigma X : " + sigmaX);

        // menghitung rata-rata
        rerataX = sigmaX / N;
        System.out.println("X bar   : " + rerataX);
    }
    public static void main(String[] args) {
        new Soal2();
    }
}

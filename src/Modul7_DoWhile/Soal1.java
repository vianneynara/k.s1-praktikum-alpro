package Modul7_DoWhile;

import java.util.Scanner;

public class Soal1 {
    public Soal1() {
        Scanner in = new Scanner(System.in);
        int pil;
        do {
            System.out.print("(1) while\n (2)do while\nPilihan ? ");
            pil = in.nextInt();
        } while (!(pil == 1 || pil == 2));

        switch (pil) {
            case 1 -> {
                int N = 0; // inisialisasi N
                while (N <= 0) {
                    System.out.print("Masukkan banyak data: "); N = in.nextInt();
                }
            }
            case 2 -> {
                int N;
                do {
                    System.out.print("Masukkan banyak data: "); N = in.nextInt();
                } while (N <= 0);
            }
        }
    }
    public static void main(String[] args)  {
        new Soal1();
    }
}

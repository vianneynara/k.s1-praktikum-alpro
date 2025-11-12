package Modul8_ForLoop;

import java.util.Scanner;

public class PraktikumNo4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int bykResistor, pilihan;
        double totalHambatan = 0;

        do {
            System.out.print("Masukkan banyak resistor: "); bykResistor = in.nextInt();
        } while (bykResistor < 1);

        do {
            System.out.print("(1) Rangka seri\n(2) Rangka paralel\nMasukkan yang ingin dihitung: "); pilihan = in.nextInt();
        } while (!(pilihan == 1 || pilihan == 2));
        System.out.println();

        switch (pilihan) {
            case 1 -> {
                for (int i = 0; i < bykResistor; i++) { 
                    System.out.print("Masukkan resistor ke-" + (i+1) + ": ");
                    totalHambatan += in.nextDouble();
                }
                System.out.println();
                System.out.println("Hambatan total dari susunan seri di atas adalah R_t = " + totalHambatan + " ohm");
            }
            case 2 -> {
                for (int i = 0; i < bykResistor; i++) {
                    System.out.print("Masukkan resistor ke-" + (i+1) + ": ");
                    totalHambatan += (1 / in.nextDouble());
                }
                System.out.println();
				System.out.println("Hambatan total dari susunan paralel di atas adalah (1/R_t) = " + totalHambatan + " ohm");
				System.out.println("atau R_t = " + (1 / totalHambatan) + " ohm");
            }
        }
    }
}

package Modul3_InputOutput;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Soal6ResistorParalel {
    public static void main(String[] args) {
        double r1, r2, r3, rt;
        Scanner inputData = new Scanner(System.in);
        DecimalFormat format = new DecimalFormat("0.#");

        System.out.print("Masukkan nilai resistor 1: ");
        r1 = inputData.nextDouble();

        System.out.print("\nMasukkan nilai resistor 2: ");
        r2 = inputData.nextDouble();

        System.out.print("\nMasukkan nilai resistor 3: ");
        r3 = inputData.nextDouble();

        rt = 1 / ((1 / r1) + (1 / r2) + (1 / r3));

        System.out.printf("\nBesar tahanan total paralel adalah %s ohm.", format.format(rt));
    }
}

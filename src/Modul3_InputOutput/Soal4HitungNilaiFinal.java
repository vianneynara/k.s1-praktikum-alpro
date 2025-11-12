package Modul3_InputOutput;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Soal4HitungNilaiFinal {
    public static void main(String[] args) {
        double us1, us2, uas, nilaiFinal;
        Scanner inputData = new Scanner(System.in);
        DecimalFormat format = new DecimalFormat("0.#");

        System.out.print("Nilai US 1: ");
        us1 = inputData.nextDouble();
        System.out.print("Nilai US 2: ");
        us2 = inputData.nextDouble();
        System.out.print("Nilai UAS : ");
        uas = inputData.nextDouble();

        System.out.println("--------------------");
        nilaiFinal = 0.3 * us1 + 0.3 * us2 + 0.49 * uas;
        System.out.println("Nilai final prodi: " + format.format(nilaiFinal));
    }
}

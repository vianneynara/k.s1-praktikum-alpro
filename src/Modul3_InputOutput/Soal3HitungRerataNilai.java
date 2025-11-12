package Modul3_InputOutput;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Soal3HitungRerataNilai {
    public static void main(String[] args) {
        double tugas1, tugas2, tugas3, rerataNilai;
        Scanner inputData = new Scanner(System.in);
        DecimalFormat format = new DecimalFormat("0.#");

        System.out.print("Nilai tugas 1: ");
        tugas1 = inputData.nextDouble();
        System.out.print("Nilai tugas 2: ");
        tugas2 = inputData.nextDouble();
        System.out.print("Nilai tugas 3: ");
        tugas3 = inputData.nextDouble();

        System.out.println("--------------------");
        rerataNilai = (tugas1 + tugas2 + tugas3) / 3;
        System.out.println("Nilai rata-rata: " + format.format(rerataNilai));
    }
}

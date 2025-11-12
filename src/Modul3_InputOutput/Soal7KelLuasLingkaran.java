package Modul3_InputOutput;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Soal7KelLuasLingkaran {
    public static  void main(String[] args) {
        double
          jejari,
          kelLingkaran,
          luasLingkaran;
        Scanner inputData = new Scanner(System.in);
        DecimalFormat format = new DecimalFormat("0.#");

        System.out.print("Masukkan nilai jari-jari: ");
        jejari = inputData.nextDouble();

        kelLingkaran = 2 * (22.0 / 7) * jejari;
        luasLingkaran = (22.0 / 7) * jejari * jejari;


        System.out.printf("\nKeliling lingkaran : %s", format.format(kelLingkaran));
        System.out.printf("\nLuas lingkaran     : %s\n", format.format(luasLingkaran));
    }
}

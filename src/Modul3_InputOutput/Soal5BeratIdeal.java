package Modul3_InputOutput;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Soal5BeratIdeal {
    public static void main(String[] args) {
        String namaUser;
        double tinggiBadan, beratIdeal;
        Scanner inputData = new Scanner(System.in);
        DecimalFormat format = new DecimalFormat("0.#");

        System.out.print("Masukkan nama anda: ");
        namaUser = inputData.nextLine();

        System.out.print("\nMasukkan tinggi anda (cm): ");
        tinggiBadan = inputData.nextDouble();

        beratIdeal = tinggiBadan - 100;

        System.out.printf("\nBerat ideal anda adalah %s kg.", format.format(beratIdeal));
    }
}

package Modul3_InputOutput;

import java.util.Scanner;

public class KalkulatorLuasSegitiga {

    public static void main(String[] args) {
        Scanner inputAngka = new Scanner(System.in);
        int alasSegitiga, tinggiSegitiga;
        double luasSegitiga;

        System.out.print("Masukkan alas: ");
        alasSegitiga = inputAngka.nextInt();

        System.out.print("Masukkan tinggi: ");
        tinggiSegitiga = inputAngka.nextInt();

        luasSegitiga = 0.5 * alasSegitiga * tinggiSegitiga;

        String stringLuasSegitiga= String.valueOf(luasSegitiga);

        System.out.print("\n" + stringLuasSegitiga + "\n");
        System.out.print("\n" + stringLuasSegitiga.substring(stringLuasSegitiga.length() - 2) + "\n");

        if (stringLuasSegitiga.substring(stringLuasSegitiga.length() - 2).equals(".0")) {

        }

        System.out.printf("\nNilai alas adalah %s cm.\n", alasSegitiga);
        System.out.printf("Nilai tinggi adalah %s cm.\n", tinggiSegitiga);
        System.out.printf("\nLuas segitiga dari nilai diatas adalah %s cm.", luasSegitiga);
    }
}

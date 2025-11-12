package Modul3_InputOutput;

import java.text.DecimalFormat;
import java.util.Scanner;
import static java.lang.Math.sqrt;
import static java.lang.Math.pow;
import static java.lang.Math.abs;

public class Soal8KelLuasSegitiga {
    public static void main(String[] args) {
        double x1, y1, x2, y2, x3, y3, titikA, titikB, titikC, kelSegitiga, setSegitiga, luasSegitiga;
        Scanner inputData = new Scanner(System.in);
        DecimalFormat format = new DecimalFormat("0.#");

        System.out.println("| Keliling, setengah keliling, dan luas segitiga dengan kordinat |\n");

        System.out.print("Masukkan nilai absis 1   : ");
        x1 = inputData.nextDouble();
        System.out.print("Masukkan nilai ordinat 1 : ");
        y1 = inputData.nextDouble();

        System.out.print("Masukkan nilai absis 2   : ");
        x2 = inputData.nextDouble();
        System.out.print("Masukkan nilai ordinat 2 : ");
        y2 = inputData.nextDouble();

        System.out.print("Masukkan nilai absis 3   : ");
        x3 = inputData.nextDouble();
        System.out.print("Masukkan nilai ordinat 3 : ");
        y3 = inputData.nextDouble();
        // Perhitungan

        titikA = sqrt(pow((abs(x1-x2) + abs(y1-y2)), 2));
        titikB = sqrt(pow((abs(x2-x3) + abs(y2-y3)), 2));
        titikC = sqrt(pow((abs(x3-x1) + abs(y3-y1)), 2));

        kelSegitiga = titikA + titikB + titikC;
        setSegitiga = kelSegitiga / 2;
        luasSegitiga = sqrt(kelSegitiga * (kelSegitiga - titikA) * (kelSegitiga - titikB) * (kelSegitiga - titikC));

        System.out.printf("\nKeliling segitiga adalah %s", format.format(kelSegitiga));
        System.out.printf("\nSetengah keliling segitiga adalah %s", format.format(setSegitiga));
        System.out.printf("\nLuas segitiga adalah %s\n", format.format(luasSegitiga));
    }
}

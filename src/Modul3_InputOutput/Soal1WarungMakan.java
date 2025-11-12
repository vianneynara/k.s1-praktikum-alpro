package Modul3_InputOutput;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Soal1WarungMakan {
    public static void main(String[] args) {
        int HARGA_MAKAN = 8000, HARGA_LAUK = 3000, HARGA_MINUM = 2000;
        int jumlahMakan, jumlahLauk, jumlahMinum;
        double hargaTotal;
        Scanner inputData = new Scanner(System.in);
        DecimalFormat format = new DecimalFormat("0.##");

        System.out.print("Jumlah Makanan : ");
        jumlahMakan = inputData.nextInt();
        System.out.print("Jumlah Lauk    : ");
        jumlahLauk = inputData.nextInt();
        System.out.print("Jumlah Minum   : ");
        jumlahMinum = inputData.nextInt();

        System.out.println("--------------------");
        hargaTotal = HARGA_MAKAN * jumlahMakan + HARGA_LAUK * jumlahLauk + HARGA_MINUM * jumlahMinum;
        System.out.print("Harga Total    : " + format.format(hargaTotal));
    }
}

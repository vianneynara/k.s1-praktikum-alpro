package Modul3_InputOutput;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Soal2TokoKelontong {
    public static void main(String[] args) {
        int hargaBarang, jumlahBarang;
        double DISKON = 0.2, hargaDiskon, hargaTotalMentah, hargaTotalAkhir;
        Scanner inputData = new Scanner(System.in);
        DecimalFormat format = new DecimalFormat("0.#");

        System.out.print("Harga barang  : ");
        hargaBarang = inputData.nextInt();
        System.out.print("Jumlah barang : ");
        jumlahBarang = inputData.nextInt();

        System.out.println("------------------------------");
        hargaTotalMentah = hargaBarang * jumlahBarang;
        hargaDiskon = DISKON * hargaTotalMentah;
        hargaTotalAkhir = hargaTotalMentah - hargaDiskon;

        System.out.println("Harga sebelum diskon : " +  format.format(hargaTotalMentah));
        System.out.println("Potongan diskon      : " + format.format(hargaDiskon));
        System.out.println("Harga akhir          : " + format.format(hargaTotalAkhir));
    }
}

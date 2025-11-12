package Modul6_ForWhile;

import java.util.Scanner;

public class Nomor7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int banyakData;
        double rentangData, maxData = 0.0, minData = 0.0, isiData, rerataData, variansiData = 0.0, deviasiData, totalData = 0.0, totalVariansi = 0.0;

        System.out.print("Masukkan banyak data yang akan diolah: "); banyakData = in.nextInt();
        int i = 0;
        while (i < banyakData) {
            System.out.printf("Data ke %s ? ", (i+1)); isiData = in.nextDouble();
            totalData += isiData;
            totalVariansi += Math.pow(isiData, 2);

            if (i == 0) maxData = isiData;
            else if (isiData > maxData) maxData = isiData;

            if (i == 0) minData = isiData;
            else if (isiData < minData) minData = isiData;

            i++;
        }

        rentangData = maxData - minData;
        rerataData = totalData / banyakData;
        variansiData = ((totalVariansi) - banyakData * Math.pow(rerataData, 2)) / banyakData;
        deviasiData = Math.sqrt(variansiData);

        System.out.println("========================================");
        System.out.println("Data terbesar   : " + maxData);
        System.out.println("Data terkecil   : " + minData);
        System.out.println("Rentang data    : " + rentangData);
        System.out.println("Rata-rata data  : " + rerataData);
        System.out.println("Variansi        : " + variansiData);
        System.out.println("Deviasi         : " + deviasiData);
    }
}

package Modul6_ForWhile;

import java.util.Scanner;

public class Nomor6 {
    public static void main(String[] args) {
        int banyakData;
        double rerataData, totalData = 0.0;
        Scanner in = new Scanner(System.in);

        System.out.print("Banyak data yang akan diproses: "); banyakData = Integer.parseInt(in.nextLine());

        int i = 0;
        while (i < banyakData) {
            System.out.printf("Data ke %s ? ", (i + 1)); totalData += Double.parseDouble(in.nextLine());
            i++;
        }

        rerataData = totalData / banyakData;
        System.out.println("Rata-rata data adalah = " + rerataData);
    }
}

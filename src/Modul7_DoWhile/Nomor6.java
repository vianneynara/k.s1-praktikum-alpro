package Modul7_DoWhile;

import java.sql.Struct;
import java.util.Scanner;

public class Nomor6 {
    public void nomor6DoWhile() {
        int banyakData;
        double rerataData, totalData = 0.0;
        Scanner in = new Scanner(System.in);

        System.out.print("Banyak data yang akan diproses: "); banyakData = Integer.parseInt(in.nextLine());

        int x = 0;
        do {
            System.out.printf("Data ke %s ? ", (x+1)); totalData += Double.parseDouble(in.nextLine());
            x++;
        } while (x < banyakData);

        rerataData = totalData / banyakData;
        System.out.println("Rata-rata data adalah = " + rerataData);
    }
    public void nomor6ForLoop() {
        int banyakData;
        double rerataData, totalData = 0.0;
        Scanner in = new Scanner(System.in);

        System.out.print("Banyak data yang akan diproses: "); banyakData = Integer.parseInt(in.nextLine());
        for (int i = 0; i < banyakData; i++) {
            System.out.printf("Data ke %s ? ", (i+1)); totalData += Double.parseDouble(in.nextLine());
        }

        rerataData = totalData / banyakData;
        System.out.println("Rata-rata data adalah = " + rerataData);
    }
    public static void main(String[] args) {
        new Nomor6().nomor6ForLoop();
    }
}

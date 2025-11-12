package Modul5_SwitchCase;

import java.util.Scanner;

public class Soal4 {
    public static void main(String[] args) {
        String ukuranBaju;
        double hargaSatuan = 0, jumlahBaju, hargaTotal = 0;
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan ukuran baju  : ");
        ukuranBaju = in.nextLine().toUpperCase();
        System.out.print("Masukkan jumlah baju  : ");
        jumlahBaju = in.nextDouble();
        
        switch (ukuranBaju) {
            case "S":
                hargaSatuan = 30000; break;
            case "M":
                hargaSatuan = 38000; break;
            case "L":
                hargaSatuan = 45000; break;
            case "XL":
                hargaSatuan = 50000; break;
            case "XXL":
                hargaSatuan = 60000; break;
            default:
                System.out.println("Ukuran yang tersedia hanya: \n S, M, L, XL, XXL");
                System.exit(0);
        }

        hargaTotal = jumlahBaju * hargaSatuan;
        System.out.printf("Harga satuan ukuran %s adalah Rp.%,.2f\n", ukuranBaju, 
                hargaSatuan);
        System.out.printf("Harga totalnya   : Rp.%,.2f\n", hargaTotal);
    }
}

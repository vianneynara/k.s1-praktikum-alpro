package Modul4_IfElse;

import java.util.Scanner;

public class BungaBank {
    public static void main(String[] args) {
        double deposito, bunga; // variabel untuk menyimpan data deposito dan bunganya
        Scanner dataBank = new Scanner(System.in);

        System.out.print("Masukkan jumlah deposito anda: ");
        deposito = dataBank.nextDouble(); // membaca keyboard, memasukkannya ke deposito

        if (deposito >= 50000000) {
            bunga = 0.01 * deposito;
        }
        else {
            bunga = 0.0075 * deposito;
        }
        System.out.printf("Bunga deposito anda per bulan adalah Rp.%,.2f\n", bunga);
    }
}

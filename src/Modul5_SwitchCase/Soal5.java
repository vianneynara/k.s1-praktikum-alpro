package Modul5_SwitchCase;

import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        int gajiPokok, golongan, masaKerja;
        double bonusAkhir = 0;
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan gaji pokok anda    : ");
        gajiPokok = in.nextInt();
        if (gajiPokok <= 0) { // invalid input range handler
            System.out.println("Gaji pokok harus lebih besar dari 0 rupiah.");
        } else {
            System.out.print("Masukkan golongan gaji anda : ");
            golongan = in.nextInt();
            if ((golongan < 1) || (golongan > 4)) { // invalid input range handler
                System.out.println("Jangkauan golongan gaji hanya 1-4.");
            } else {
                System.out.print("Masukkan masa kerja anda    : ");
                masaKerja = in.nextInt();
                if ((masaKerja < 1) || (masaKerja > 30)) { // invalid input range handler
                    System.out.println("Jangkauan masa kerja hanya 1-30 tahun.");
                } else {
                    switch (golongan) { // menghitung bonus akhir yang didapatkan
                        case 1:
                            if (masaKerja <= 10) {
                                bonusAkhir = 0.5 * gajiPokok;
                            } else if (masaKerja <= 20) {
                                bonusAkhir = 0.6 * gajiPokok;
                            } else {
                                bonusAkhir = 0.7 * gajiPokok;
                            }
                            break;
                        case 2:
                            if (masaKerja <= 10) {
                                bonusAkhir = 0.6 * gajiPokok;
                            } else if (masaKerja <= 20) {
                                bonusAkhir = 0.7 * gajiPokok;
                            } else {
                                bonusAkhir = 0.8 * gajiPokok;
                            }
                            break;
                        case 3:
                            if (masaKerja <= 10) {
                                bonusAkhir = 0.7 * gajiPokok;
                            } else if (masaKerja <= 20) {
                                bonusAkhir = 0.8 * gajiPokok;
                            } else {
                                bonusAkhir = 0.9 * gajiPokok;
                            }
                            break;
                        case 4:
                            if (masaKerja <= 10) {
                                bonusAkhir = 0.8 * gajiPokok;
                            } else if (masaKerja <= 20) {
                                bonusAkhir = 0.9 * gajiPokok;
                            } else {
                                bonusAkhir = gajiPokok;
                            }
                            break;
                        default:
                            System.out.println("Error.");
                    }
                    if (!(bonusAkhir == 0)) { // mencetak bonus akhir jika ada
                        System.out.printf("Bonus akhir tahun anda adalah Rp.%,.2f", 
                                bonusAkhir);
                    }
                }
            }
        }
    }
}

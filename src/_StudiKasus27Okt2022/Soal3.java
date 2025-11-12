package _StudiKasus27Okt2022;

import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        // Variable initialization
        String HEADER = """
                ========================================
                Body Mass Index Calculator
                ========================================
                """;
        double beratBadan, tinggiBadan, bodyMassIndexNominal;
        Scanner in = new Scanner(System.in);

        System.out.println(HEADER);
        // Input
        System.out.print("Masukkan berat anda (kg)  : "); beratBadan = in.nextDouble();
        System.out.print("Masukkan tinggi anda (cm) : "); tinggiBadan = in.nextDouble();

        // Process
        bodyMassIndexNominal = beratBadan / (tinggiBadan/100);

        // Output
        if (bodyMassIndexNominal < 18) {
            System.out.println("Berat badan kamu masuk dalam kategori KURANG");
        } else if (bodyMassIndexNominal < 25) {
            System.out.println("Berat badan kamu masuk dalam kategori NORMAL");
        } else if (bodyMassIndexNominal < 40) {
            System.out.println("Berat badan kamu masuk dalam kategori BERLEBIH");
        } else {
            System.out.println("TANGANI BERAT BADAN ANDA SECEPATNYA!!!");
        }
    }
}

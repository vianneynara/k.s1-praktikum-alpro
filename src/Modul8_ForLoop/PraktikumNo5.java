package Modul8_ForLoop;

import java.util.Scanner;

public class PraktikumNo5 {
    public static void main(String[] args) {
        int banyakData; // N
        double totalKuadrat = 0.0, totalAkar = 0.0, totalTidakNol = 0.0;
        double tempInput;
        Scanner in = new Scanner(System.in);

        // input awal
        System.out.print("Masukkan banyak bilangan: "); banyakData = in.nextInt();
        for (int i = 0; i < banyakData; i++) {
            System.out.print("Masukkan bilangan ke-" + (i+1) + ": ");
            tempInput = in.nextDouble();

            totalKuadrat += Math.pow(tempInput, 2);
            totalAkar += Math.sqrt(tempInput);
            if (!(tempInput == 0)) totalTidakNol += (1/tempInput);
        }

        // output
        System.out.println();
        System.out.println("Jumlah data dikuadratkan\t: " + totalKuadrat);
        System.out.println("Jumlah data diakarkan\t\t: " + totalAkar);
        System.out.println("Jumlah data tidak nol\t\t: " + totalTidakNol);
    }
}

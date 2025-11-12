package Modul4_IfElse;

import java.util.Arrays;
import java.util.Scanner;

public class Soal1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double[] listBilangan = new double[3];

        System.out.print("Bilangan 1: ");
        listBilangan[0] = in.nextDouble();
        System.out.print("Bilangan 2: ");
        listBilangan[1] = in.nextDouble();
        System.out.print("Bilangan 3: ");
        listBilangan[2] = in.nextDouble();

        Arrays.sort(listBilangan);
        
        System.out.print("Urutan 3 bilangan di atas dari kecil ke besar adalah ");
        for (int i = 0; i < listBilangan.length; i++) {
            System.out.print(listBilangan[i]);
            if (i < (listBilangan.length - 1)) {
                System.out.print(", ");
            }
        }
    }
}

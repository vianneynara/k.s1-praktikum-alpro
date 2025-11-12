package Modul9_NestedLoop;

import java.util.Scanner;

public class PraktikumNo6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int N, matrix;

        System.out.print("Masukkan nilai N (X x Y): "); N = in.nextInt();
        //long startTime = System.currentTimeMillis();
        for (int row = 0; row < N; row++) {
            for (int col = 0; col < N; col++) {
                matrix = 0;
                if (row == col) matrix = 1;
                System.out.printf("%3d", matrix);
            }
            System.out.println();
        }
        //long endTime = System.currentTimeMillis();
        //System.out.println("\nThat took " + (endTime - startTime) + " milliseconds");
    }
}

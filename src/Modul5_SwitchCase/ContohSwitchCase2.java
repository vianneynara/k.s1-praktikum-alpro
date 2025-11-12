package Modul5_SwitchCase;

import java.util.Scanner;

public class ContohSwitchCase2 {
    public static void main(String[] args) {
        char N;
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan huruf     : ");
        N = in.next().charAt(0);

        switch ( Character.toUpperCase(N) ) { // (Andaikan N adalah bilangan bulat positif (int).)
            case 'A':
                System.out.println("Sempurna");
                break;
            case 'B':
                System.out.println("Bagus");
                break;
            case 'C':
                System.out.println("Cukup");
                break;
            case 'D':
                System.out.println("Wajib ngulang");
                break;
            case 'E':
                System.out.println("Harus ngulang");
                break;
            case 'F':
                System.out.println("Pulang aja");
                break;
            default:
                System.out.println("Input yang dimasukkan invalid.");
        }
    }
}

package Modul5_SwitchCase;

import java.util.Scanner;

public class ContohSwitchCase1 {
    public static void main(String[] args) {
        byte N;
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan bilangan : ");
        N = in.nextByte();

        switch ( N ) { // (Andaikan N adalah bilangan bulat positif (int).)
            case 1:
                System.out.println("Bilangan tersebut adalah 1.");
                break;
            case 2:
            case 4:
            case 8:
                System.out.println("Bilangan tersebut adalah 2, 4, atau 8.");
                System.out.println("yakni bilangan kelipatan 2 dan kurang dari 10");
                break;
            case 3, 6, 9:
                System.out.println("Bilangan tersebut adalah 3, 6, atau 9.");
                System.out.println("(yakni bilangan kelipatan 3 dan kurang dari 10");
                break;
            case 5:
                System.out.println("Bilangan tersebut adalah 5.");
                break;
            default:
                System.out.println("Bilangan tersebut adalah 7 atau lebih dari 9.");
        }
    }
}

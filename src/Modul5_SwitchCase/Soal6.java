package Modul5_SwitchCase;

import java.util.Scanner;

public class Soal6 {
    private enum Agama{HINDU, BUDDHA, YAHUDI, KATOLIK, KRISTEN, ISLAM;}
    public static void main(String[] args) {
        String namaAgama;
        Scanner in = new Scanner(System.in);

        System.out.println("Nama agama:\n 1. Hindu\n 2. Buddha\n 3. Yahudi\n 4. Katolik\n 5. Kristen\n 6. Islam");
        System.out.print("Masukkan agama  : ");
        namaAgama = in.nextLine();

        switch (Agama.valueOf(namaAgama.toUpperCase())) {
            case HINDU:
                System.out.println("Kitab sucinya Veda, tidak ada nabi.");
                break;
            case BUDDHA:
                System.out.println("Kitab sucinya Tripitaka, nabinya Sidarta Gautama.");
                break;
            case YAHUDI:
                System.out.println("Kitab sucinya Taurat, nabinya Musa.");
                break;
            case KATOLIK, KRISTEN:
                System.out.println("Kitab sucinya Injil, nabinya Yesus.");
                break;
            case ISLAM:
                System.out.println("Kitab sucinya Al-Quran, nabinya Muhammad.");
                break;
            default:
                System.out.println("Penulisan nama agama salah/tidak terdaftar disini!");
        }
    }
}

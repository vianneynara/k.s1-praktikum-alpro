package Modul5_SwitchCase;

import java.util.Scanner;
public class Soal6versi2 {
    private enum Agama{
        HINDU("Veda", "tidak ada"),
        BUDHA("Tripitaka", "Sidarta Gautama"),
        YAHUDI("Taurat", "Musa"),
        KATOLIK("Injil", "Yesus"),
        KRISTEN("Injil", "Yesus"),
        ISLAM("Al-Quran", "Muhammad");

        final String kitabSuci, nabi; // gunakan final agar tidak bisa diubah nilainya
        Agama (String kitabSuci, String nabi) { // inisiasi nilai dari konstanta Agama
            this.kitabSuci = kitabSuci;
            this.nabi = nabi;
        }
    }
    public static void main(String[] args) {
        String namaAgama;
        Scanner in = new Scanner(System.in);

        System.out.println("""
                Nama agama:
                1. Hindu
                2. Budha
                3. Yahudi
                4. Katolik
                5. Kristen
                6. Islam
                """);
        System.out.print("Masukkan agama  : ");
        namaAgama = in.nextLine();

        switch (Agama.valueOf(namaAgama.toUpperCase())) {
            case HINDU:
                System.out.printf("Kitab sucinya %s, nabinya %s.",
                        Agama.HINDU.kitabSuci, Agama.HINDU.nabi);
                break;
            case BUDHA:
                System.out.printf("Kitab sucinya %s, nabinya %s.",
                        Agama.BUDHA.kitabSuci, Agama.BUDHA.nabi);
                break;
            case YAHUDI:
                System.out.printf("Kitab sucinya %s, nabinya %s.",
                        Agama.YAHUDI.kitabSuci, Agama.YAHUDI.nabi);
                break;
            case KATOLIK, KRISTEN:
                System.out.printf("Kitab sucinya %s, nabinya %s.",
                        Agama.KATOLIK.kitabSuci, Agama.KATOLIK.nabi);
                break;
            case ISLAM:
                System.out.printf("Kitab sucinya %s, nabinya %s.",
                        Agama.ISLAM.kitabSuci, Agama.ISLAM.nabi);
                break;
            default:
                System.out.println("Error.");
        }
    }
}

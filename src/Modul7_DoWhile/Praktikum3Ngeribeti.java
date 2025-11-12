package Modul7_DoWhile;/* PRAKTIKUM 3
* NAME      : YOHANES MARIA VIANNEY NARA NARWANDARU
* NIM       : 225314091
* CONTACT   : narwandaru.nara@gmail.com / IG@viannneynara / WA@0856340761830
* PROJECT   : Game tebak angka dan acak dadu (terminal)
* */

import java.util.Scanner;

public class Praktikum3Ngeribeti {
    static Praktikum3Ngeribeti app = new Praktikum3Ngeribeti();
    public void gameTebakAngka() {
        // game tebak angka
        try {
            int bilKom, bilUser, level;
            Scanner in = new Scanner(System.in);

            System.out.println("<GAME TEBAK ANGKA>\n"); // header

            do { //menentukan level
                System.out.print("Masukkan level (1/2/3): ");
                level = in.nextInt();
            } while (!(level == 1 || level == 2 || level == 3));
            if (level == 1) {
                System.out.println("Anda memilih level 1 (mudah).");
                level = 100;
            }
            else if (level == 2) {
                System.out.println("Anda memilih level 2 (sedang).");
                level = 200;
            }
            else {
                System.out.println("Anda memilih level 3 (sulit).");
                level = 300;
            }

            System.out.println("\nMengacak angka...");
            bilKom = (int) (level * Math.random() + 1);
            Thread.sleep(2000); // memberi delay 2 detik

            int kesempatan = 10;
            do {
                kesempatan--; // inkrementasi banyak tebakan
                System.out.print("Masukkan tebakan bilangan: "); bilUser = in.nextInt();
                if (bilUser == bilKom) {
                    System.out.println("\nSelamat anda menang!\n");
                    app.menu(); // kembali ke menu
                } else if (kesempatan == 0) {
                    System.out.println("\nAnda kalah!\n");
                    app.menu(); // kembali ke menu
                }

                System.out.println("Anda memiliki " + kesempatan + " kesempatan lagi.");

                if (bilUser < bilKom) System.out.println("Acakan lebih besar dari yang dimasukkan.\n");
                else System.out.println("Acakan lebih kecil dari yang dimasukkan.\n");

            } while (kesempatan > 0);

        } catch (InterruptedException e) { // aksi yang dilakukan jika ada interupsi Thread delay
            Thread.currentThread().interrupt();
            System.out.println("Delay terinterupsi.");
        }
    }

    public void gameAcakDadu() {
        // game dadu
        int diceCount, diceValueSum, jumlahHasil;
        Scanner in = new Scanner(System.in);

        System.out.println("<GAME ACAK DADU>\n"); // header
        do {
            System.out.print("Berapa dadu yang ingin dipakai (1-5)? ");
            diceCount = in.nextInt();
        } while (!(diceCount >= 1 && diceCount <= 5));

        int[] diceValue = new int[diceCount];

        do {
            System.out.printf("Berapa jumlah hasil yang diinginkan (%s-%s)? ", diceCount, diceCount * 6);
            jumlahHasil = in.nextInt();
        } while (!(jumlahHasil >= diceCount && jumlahHasil <= diceCount * 6));

        System.out.println("Memulai pelemparan dadu...");

        int count = 0;
        do {
            count++;
            //System.out.println("(Proses pelemparan dadu ke-" + count + "):");
            diceValueSum = 0;
            for (int i = 0; i < diceCount; i++) {
                diceValue[i] = (int) (6 * Math.random() + 1);
                diceValueSum += diceValue[i];
                //System.out.printf("\tsisi dadu %s -> %s\n", (i+1), diceValue[i]);
            }
        } while (!(diceValueSum == jumlahHasil));

        System.out.printf(
                """
                
                Dibutuhkan %s pelemparan untuk mendapatkan jumlah %s.
                """,
                count, jumlahHasil
        );
        for (int i = 0; i < diceCount; i++) {
            System.out.printf("\tsisi dadu %s terakhir -> %s\n", (i+1), diceValue[i]);
        }
        System.out.println("");
        app.menu(); // kembali ke menu
    }

    public void menu() {
        int pilihanGame;
        Scanner in = new Scanner(System.in);

        System.out.println("<MENU UTAMA>\n(1) Game Tebak Angka\n(2) Game Dadu\n(3) Keluar");
        do {
            System.out.print("Masukkan pilihan: "); pilihanGame = Integer.parseInt(in.nextLine());
        } while (
                !(pilihanGame == 1 || pilihanGame == 2 || pilihanGame == 3)
        );

        switch (pilihanGame) {
            case 1 -> {
                System.out.println("Memuat game tebak angka...");
                app.gameTebakAngka();
            }
            case 2 -> {
                System.out.println("Memuat game acak dadu...");
                app.gameAcakDadu();
            }
            case 3 -> {
                System.out.println("\nTerima kasih telah menggunakan program ini.");
                System.exit(0);
            }
        }
    }

    public static void main(String[] args) {
        app.menu();
    }
}

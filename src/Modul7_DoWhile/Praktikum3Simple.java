package Modul7_DoWhile;

import java.util.Scanner;

public class Praktikum3Simple {
    public static void main(String[] args) {
        int pilihanGame;
        int bilKom, bilUser; // untuk game tebak angka
        int jumlahHasil, sisiDaduA, sisiDaduB; // untuk game percobaan dadu
        Scanner in = new Scanner(System.in);

        while (true) { // loop aplikasi utama (dari menu)
            System.out.println("<MENU UTAMA>\n(1) Game Tebak Angka\n(2) Game Dadu\n(3) Keluar");
            do {
                System.out.print("Masukkan pilihan: "); pilihanGame = in.nextInt();
            } while ( // jika masukan pengguna tidak tercantum pada menu
                    !(pilihanGame == 1 || pilihanGame == 2 || pilihanGame == 3)
            );

            switch (pilihanGame) { // proses pemilihan menu
                case 1 -> { // game tebak bilangan
                    System.out.println("\nMengacak angka...");
                    bilKom = (int) (100 * Math.random() + 1);

                    int kesempatan = 10; // banyaknya kesempatan
                    do {
                        kesempatan--; // inkrementasi banyak tebakan
                        System.out.print("Masukkan tebakan bilangan: ");
                        bilUser = in.nextInt();
                        if (bilUser == bilKom) {
                            System.out.println("\nSelamat anda menang!\n");
                            break; // kembali ke menu
                        } else if (kesempatan == 0) {
                            System.out.println("\nAnda kalah!\n");
                            break; // kembali ke menu
                        }

                        System.out.print("Anda memiliki " + kesempatan + " kesempatan lagi. ");

                        if (bilUser < bilKom) {
                            System.out.println("Acakan lebih besar dari yang dimasukkan.\n");
                        }
                        else System.out.println("Acakan lebih kecil dari yang dimasukkan.\n");

                    } while (kesempatan > 0);
                } // kembali ke menu

                case 2 -> { // game dadu
                    do {
                        System.out.print("\nMasukkan jumlah hasil yang diinginkan (2-12): ");
                        jumlahHasil = in.nextInt();
                    } while (!(jumlahHasil > 1 && jumlahHasil <= 12));
                    System.out.println("jumlahHasil = " + jumlahHasil);
                    System.out.println("Memulai pelemparan dadu...");
                    
                    int count = 0; // variabel menghitung pelemparan
                    do { // menghitung nilai yang didapat dari pengacakan dadu
                        count++; // inkrementasi jumlah perulangan
                        System.out.println("Perulangan ke-" + count);
                        sisiDaduA = (int) (6 * Math.random() + 1);
                        System.out.println("Dadu A = " + sisiDaduA);
                        sisiDaduB = (int) (6 * Math.random() + 1);
                        System.out.println("Dadu B = " + sisiDaduB);
                        System.out.println();
                    } while (!(sisiDaduA + sisiDaduB == jumlahHasil));
                    System.out.printf(
                            """
                                    Dibutuhkan %s pelemparan untuk mendapatkan jumlah %s.
                                    Pada pelemparan terakhir, dadu A bernilai %s dan dadu B bernilai %s.

                                    """,
                            count, jumlahHasil, sisiDaduA, sisiDaduB
                    );
                }
                case 3 -> { // keluar
                    System.out.println("\nTerima kasih telah menggunakan program ini.");
                    System.exit(0); // keluar dari program
                }
            }
        }
    }
}

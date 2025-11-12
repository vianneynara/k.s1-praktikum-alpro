package _StudiKasus27Okt2022;

import java.util.Scanner;

public class Soal2 {
    public static void main(String[] args) {
        String HEADER = """
                ========================================
                Program Menghitung Berat Badan Ideal
                ========================================
                """,
                OPSI = """
                Pilihan:
                1) Laki-laki
                2) Perempuan
                """;

        double tinggiBadan, beratBadan, beratIdeal = 0;
        String gender;
        Scanner in = new Scanner(System.in);

        System.out.println(HEADER);
        System.out.print("Masukkan gender anda      : "); gender = in.nextLine();
        System.out.print("Masukkan berat anda (kg)  : "); beratBadan = in.nextDouble();
        System.out.print("Masukkan tinggi anda (cm) : "); tinggiBadan = in.nextDouble();

        switch (gender.toLowerCase()) {
            case "1", "laki-laki" -> {
                beratIdeal = (tinggiBadan - 100) - ((tinggiBadan - 100) * 0.1);
            } case "2", "perempuan" -> {
                beratIdeal = (tinggiBadan - 100) - ((tinggiBadan - 100) * 0.15);
            } default -> {
                System.out.println("Gender tidak valid.");
                System.exit(0);
            }
        }
        if (beratIdeal != 0) System.out.printf("Berat badan ideal anda adalah %s KG.", beratIdeal);
    }
}

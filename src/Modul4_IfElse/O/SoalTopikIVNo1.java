package Modul4_IfElse.O;

public class SoalTopikIVNo1 {
    public static void main(String[] args) {
        int x = 3, y = 5, z = 2, u = 3;

        boolean Soal1 = (x == u);
        boolean Soal2 = (x != u);
        boolean Soal3 = (!(x >= u) && (y != z));
        boolean Soal4 = ((y == x) || (u > z));
        boolean Soal5 = (((x +2) < 10) && ((y - 2) < 5) || ((u + 4)) < z);

        System.out.printf("Soal 1 bernilai: %s\n", apakah(Soal1));
        System.out.printf("Soal 2 bernilai: %s\n", apakah(Soal2));
        System.out.printf("Soal 3 bernilai: %s\n", apakah(Soal3));
        System.out.printf("Soal 4 bernilai: %s\n", apakah(Soal4));
        System.out.printf("Soal 5 bernilai: %s\n", apakah(Soal5));
    }

    public static String apakah(boolean x) {
        if (x == true) {
            return "Benar";
        }
        return "Salah";
    }
}

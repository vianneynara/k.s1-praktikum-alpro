package Modul6_ForWhile;// PROGRAM MENAMPILKAN DAFTAR HARGA BENSIN DARI 1 LITER SAMPAI DENGAN 20 LITER

public class Nomor5 {
    public static void main(String[] args) {
        int hargaPerLiter = 6500;
        System.out.println(" | Jumlah liter | Harga (Rp)");
        System.out.println("======================================");
        for (byte i = 0; i < 20; i++) {
        System.out.printf(" | %s\t\t\t| %s\n",
                (i + 1), ((i + 1) * hargaPerLiter));
        }
        System.out.println("======================================");
    }
}

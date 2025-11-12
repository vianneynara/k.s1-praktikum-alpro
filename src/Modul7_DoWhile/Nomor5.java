package Modul7_DoWhile;

public class Nomor5 {
    public void nomor5DoWhile() {
        int hargaPerLiter = 6500;

        System.out.println("Jumlah liter\tHarga (Rp)");
        System.out.println("======================================");
        int x = 0;
        do {
            System.out.println((x + 1) + "\t\t\t\t" + ((x + 1) * hargaPerLiter));
            x++;
        } while (x < 20);
        System.out.println("======================================");
    }
    public void nomor5ForLoop() {
        int hargaPerLiter = 6500;

        System.out.println("Jumlah liter\tHarga (Rp)");
        System.out.println("======================================");
        for (int i = 0; i < 20; i++) {
            System.out.println((i + 1) + "\t\t\t\t" + ((i + 1) * hargaPerLiter));
        }
        System.out.println("======================================");
    }
    public static void main(String[] args) {
        new Nomor5().nomor5ForLoop();
    }
}

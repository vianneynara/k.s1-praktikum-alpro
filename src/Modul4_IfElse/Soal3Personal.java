package Modul4_IfElse;

import java.util.Scanner;

public class Soal3Personal {
    // https://stackoverflow.com/questions/26388812/zodiac-table-signs-for-birthdate
    public static void main(String[] args) {
        String nama, alamat;
        int tanggalLahir, bulanLahir;
        Scanner in = new Scanner(System.in);

        System.out.print("Nama                  : ");
        nama = in.nextLine();
        System.out.print("Alamat                : ");
        alamat = in.nextLine();

        System.out.print("Tanggal lahir (angka) : ");
        tanggalLahir = in.nextInt();
        if ((tanggalLahir < 1) || tanggalLahir > 31) { // Invalid input value range handler
            System.out.println("Jangkauan tanggal lahir yang anda masukkan tidak valid. Antara 1 sampai 31.");
            System.exit(0);
        }

        System.out.print("Bulan lahir (angka)   : ");
        bulanLahir = in.nextInt();
        if ((bulanLahir < 1) || (bulanLahir > 12)) { // Invalid input value range handler
            System.out.println("Jangkauan bulan lahir yang anda masukkan tidak valid. Antara 1 sampai 12.");
            System.exit(0);
        }

        switch (bulanLahir) {
            case 1 -> {
                if (tanggalLahir <= 19) {
                    System.out.println("Anda berbintang   : Capricorn");
                    System.out.println("Sifat anda        : \n\t> Bertanggung jawab, disiplin, dan dapat mengendalikan diri\n\t> Sulit memaafkan\n\t> Mandiri untuk mencapai tujuannya\n\t> Berkomitmen dengan hubungannya");
                } else {
                    System.out.println("Anda berbintang   : Aquarius");
                    System.out.println("Sifat anda        : \n\t> Pemalu dan pendiam\n\t> Progresif, original, mandiri\n\t> Ringan tangan\n\t> Mudah beradaptasi");
                }
            } case 2 -> {
                if (tanggalLahir <= 18) {
                    System.out.println("Anda berbintang   : Aquarius");
                    System.out.println("Sifat anda        : \n\t> Pemalu dan pendiam\n\t> Progresif, original, mandiri\n\t> Ringan tangan\n\t> Mudah beradaptasi");
                } else {
                    System.out.println("Anda berbintang   : Pisces");
                    System.out.println("Sifat anda        : \n\t> Intuitif dan berbelas kasih\n\t> Mengasihani diri sendiri\n\t> Sangat ramah dan memiliki banyak teman\n\t> Ringan tangan, Setia dan peduli");
                }
            } case 3 -> {
                if (tanggalLahir >= 20) {
                    System.out.println("Anda berbintang   : Pisces");
                    System.out.println("Sifat anda        : \n\t> Intuitif dan berbelas kasih\n\t> Mengasihani diri sendiri\n\t> Sangat ramah dan memiliki banyak teman\n\t> Ringan tangan, Setia dan peduli");
                } else {
                    System.out.println("Anda berbintang   : Aries");
                    System.out.println("Sifat anda        : \n\t> Berani dan semangat\n\t> Tidak sabar dan agresif\n\t> Suka berkompetisi dan berdinamika\n\t> Menjunjung tinggi cinta terhadap pasangannya");
                }
            } case 4 -> {
                if (tanggalLahir <= 19) {
                    System.out.println("Anda berbintang   : Aries");
                    System.out.println("Sifat anda        : \n\t> Berani dan semangat\n\t> Tidak sabar dan agresif\n\t> Suka berkompetisi dan berdinamika\n\t> Menjunjung tinggi cinta terhadap pasangannya");
                } else {
                    System.out.println("Anda berbintang   : Taurus");
                    System.out.println("Sifat anda        : \n\t> Bisa diandalkan dan setia\n\t> Keras kepala dan posesif\n\t> Sensual dengan lingkungannya\n\t> Tekun pada pemikiran mereka");
                }
            } case 5 -> {
                if (tanggalLahir <= 20) {
                    System.out.println("Anda berbintang   : Taurus");
                    System.out.println("Sifat anda        : \n\t> Bisa diandalkan dan setia\n\t> Keras kepala dan posesif\n\t> Sensual dengan lingkungannya\n\t> Tekun pada pemikiran mereka");
                } else {
                    System.out.println("Anda berbintang   : Gemini");
                    System.out.println("Sifat anda        : \n\t> Penyayang dan penasaran\n\t> Gampang gelisah, tidak konsisten, dan ragu\n\t> Sosial dan komunikatif\n\t> Mementingkan sentuhan fisik dalam hubungan");
                }
            } case 6 -> {
                if (tanggalLahir <= 20) {
                    System.out.println("Anda berbintang   : Gemini");
                    System.out.println("Sifat anda        : \n\t> Penyayang dan penasaran\n\t> Gampang gelisah, tidak konsisten, dan ragu\n\t> Sosial dan komunikatif\n\t> Mementingkan sentuhan fisik dalam hubungan");
                } else {
                    System.out.println("Anda berbintang   : Cancer");
                    System.out.println("Sifat anda        : \n\t> Imajinatif, setia, dan simpatik\n\t> Emosi tidak menentu dan manipulatif\n\t> Menghargai dan peduli mengenai perasaan orang lain\n\t> Lebih sulit menyatu dengan lingkungannya");
                }
            } case 7 -> {
                if (tanggalLahir <= 22) {
                    System.out.println("Anda berbintang   : Cancer");
                    System.out.println("Sifat anda        : \n\t> Imajinatif, setia, dan simpatik\n\t> Emosi tidak menentu dan manipulatif\n\t> Menghargai dan peduli mengenai perasaan orang lain\n\t> Lebih sulit menyatu dengan lingkungannya");
                } else {
                    System.out.println("Anda berbintang   : Leo");
                    System.out.println("Sifat anda        : \n\t> Kreatif dan percaya diri\n\t> Arogan dan egois\n\t> Murah hati, setia, dan ramah\n\t> Berkomitmen dan berjiwa pemimpin");
                }
            } case 8 -> {
                if (tanggalLahir <= 21) {
                    System.out.println("Anda berbintang   : Leo");
                    System.out.println("Sifat anda        : \n\t> Kreatif dan percaya diri\n\t> Arogan dan egois\n\t> Murah hati, setia, dan ramah\n\t> Berkomitmen dan berjiwa pemimpin");
                } else {
                    System.out.println("Anda berbintang   : Virgo");
                    System.out.println("Sifat anda        : \n\t> Setia dan tekun\n\t> Suka khawatir serta suka mengkritik diri sendiri dan orang lain\n\t> Kurang mampu menerima perasaan\n\t> Jarang memberikan pernyataan cinta terarah");
                }
            } case 9 -> {
                if (tanggalLahir <= 22) {
                    System.out.println("Anda berbintang   : Virgo");
                    System.out.println("Sifat anda        : \n\t> Setia dan tekun\n\t> Suka khawatir serta suka mengkritik diri sendiri dan orang lain\n\t> Kurang mampu menerima perasaan\n\t> Jarang memberikan pernyataan cinta terarah");
                } else {
                    System.out.println("Anda berbintang   : Libra");
                    System.out.println("Sifat anda        : \n\t> Kooperatif dan adil\n\t> Ragu dan menghindari konfrontasi\n\t> Mencari keseimbangan dan harmoni\n\t> Konstan dalam mencari pengetahuan");
                }
            } case 10 -> {
                if (tanggalLahir <= 22) {
                    System.out.println("Anda berbintang   : Libra");
                    System.out.println("Sifat anda        : \n\t> Kooperatif dan adil\n\t> Ragu dan menghindari konfrontasi\n\t> Mencari keseimbangan dan harmoni\n\t> Konstan dalam mencari pengetahuan");
                } else {
                    System.out.println("Anda berbintang   : Scorpip");
                    System.out.println("Sifat anda        : \n\t> Berani dan banyak akal\n\t> Gampang cemburu dan tertutup\n\t> Bersemangat, berani, dan tegas\n\t> Menghargai kejujuran dan menyimpan informasi dengan baik");
                }
            } case 11 -> {
                if (tanggalLahir >= 20) {
                    System.out.println("Anda berbintang   : Scorpip");
                    System.out.println("Sifat anda        : \n\t> Berani dan banyak akal\n\t> Gampang cemburu dan tertutup\n\t> Bersemangat, berani, dan tegas\n\t> Menghargai kejujuran dan menyimpan informasi dengan baik");
                } else {
                    System.out.println("Anda berbintang   : Sagitarius");
                    System.out.println("Sifat anda        : \n\t> Selera humor tinggi\n\t> Tidak tersaring dan tidak sabar\n\t> Extrovert, antusias, dan dinamis\n\t> Setia terhadap pasangannya");
                }
            } case 12 -> {
                if (tanggalLahir >= 18) {
                    System.out.println("Anda berbintang   : Sagitarius");
                    System.out.println("Sifat anda        : \n\t> Selera humor tinggi\n\t> Tidak tersaring dan tidak sabar\n\t> Extrovert, antusias, dan dinamis\n\t> Setia terhadap pasangannya");
                } else {
                    System.out.println("Anda berbintang   : Capricorn");
                    System.out.println("Sifat anda        : \n\t> Bertanggung jawab, disiplin, dan dapat mengendalikan diri\n\t> Sulit memaafkan\n\t> Mandiri untuk mencapai tujuannya\n\t> Berkomitmen dengan hubungannya");
                }
            }
        }
    }
}

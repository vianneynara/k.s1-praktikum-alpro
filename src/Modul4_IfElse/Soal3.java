package Modul4_IfElse;

import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        String nama, alamat;
        int tanggalLahir, bulanLahir;
        Scanner in = new Scanner(System.in);

        System.out.print("Nama              : ");
        nama = in.nextLine();
        System.out.print("Alamat            : ");
        alamat = in.nextLine();

        System.out.print("Tanggal lahir     : ");
        tanggalLahir = in.nextInt();
        if ((tanggalLahir < 1) || tanggalLahir > 31) { // Invalid input value range handler
            System.out.println("Jangkauan tanggal lahir yang anda masukkan tidak valid. Antara 1 sampai 31.");
        } else {
            System.out.print("Bulan lahir       : ");
            bulanLahir = in.nextInt();
            if ((bulanLahir < 1) || (bulanLahir > 12)) { // Invalid input value range handler
                System.out.println("Jangkauan bulan lahir yang anda masukkan tidak valid. Antara 1 sampai 12.");
            } else {
                if ((tanggalLahir >= 20 && bulanLahir == 1) || (tanggalLahir <= 18 && bulanLahir == 2)) {
                    System.out.println("Anda berbintang   : Aquarius");
                    System.out.println("""
                            Sifat anda        :\s
                            \t> Pemalu dan pendiam
                            \t> Progresif, original, mandiri
                            \t> Ringan tangan
                            \t> Mudah beradaptasi""");
                } else if ((tanggalLahir >= 19 && bulanLahir == 2) || (tanggalLahir <= 20 && bulanLahir == 3)) {
                    System.out.println("Anda berbintang   : Pisces");
                    System.out.println("""
                            Sifat anda        :\s
                            \t> Intuitif dan berbelas kasih
                            \t> Mengasihani diri sendiri
                            \t> Sangat ramah dan memiliki banyak teman
                            \t> Ringan tangan, Setia dan peduli""");
                } else if ((tanggalLahir >= 21 && bulanLahir == 3) || (tanggalLahir <= 19 && bulanLahir == 4)) {
                    System.out.println("Anda berbintang   : Aries");
                    System.out.println("""
                            Sifat anda        :\s
                            \t> Berani dan semangat
                            \t> Tidak sabar dan agresif
                            \t> Suka berkompetisi dan berdinamika
                            \t> Menjunjung tinggi cinta terhadap pasangannya""");
                } else if ((tanggalLahir >= 20 && bulanLahir == 4) || (tanggalLahir <= 20 && bulanLahir == 5)) {
                    System.out.println("Anda berbintang   : Taurus");
                    System.out.println("""
                            Sifat anda        :\s
                            \t> Bisa diandalkan dan setia
                            \t> Keras kepala dan posesif
                            \t> Sensual dengan lingkungannya
                            \t> Tekun pada pemikiran mereka""");
                } else if ((tanggalLahir >= 21 && bulanLahir == 5) || (tanggalLahir <= 20 && bulanLahir == 6)) {
                    System.out.println("Anda berbintang   : Gemini");
                    System.out.println("""
                            Sifat anda        :\s
                            \t> Penyayang dan penasaran
                            \t> Gampang gelisah, tidak konsisten, dan ragu
                            \t> Sosial dan komunikatif
                            \t> Mementingkan sentuhan fisik dalam hubungan""");
                } else if ((tanggalLahir >= 21 && bulanLahir == 6) || (tanggalLahir <= 22 && bulanLahir == 7)) {
                    System.out.println("Anda berbintang   : Cancer");
                    System.out.println("""
                            Sifat anda        :\s
                            \t> Imajinatif, setia, dan simpatik
                            \t> Emosi tidak menentu dan manipulatif
                            \t> Menghargai dan peduli mengenai perasaan orang lain
                            \t> Lebih sulit menyatu dengan lingkungannya""");
                } else if ((tanggalLahir >= 23 && bulanLahir == 7) || (tanggalLahir <= 22 && bulanLahir == 8)) {
                    System.out.println("Anda berbintang   : Leo");
                    System.out.println("""
                            Sifat anda        :\s
                            \t> Kreatif dan percaya diri
                            \t> Arogan dan egois
                            \t> Murah hati, setia, dan ramah
                            \t> Berkomitmen dan berjiwa pemimpin""");
                } else if ((tanggalLahir >= 22 && bulanLahir == 8) || (tanggalLahir <= 22 && bulanLahir == 9)) {
                    System.out.println("Anda berbintang   : Virgo");
                    System.out.println("""
                            Sifat anda        :\s
                            \t> Setia dan tekun
                            \t> Suka khawatir serta suka mengkritik diri sendiri dan orang lain
                            \t> Kurang mampu menerima perasaan
                            \t> Jarang memberikan pernyataan cinta terarah""");
                } else if ((tanggalLahir >= 23 && bulanLahir == 9) || (tanggalLahir <= 22 && bulanLahir == 10)) {
                    System.out.println("Anda berbintang   : Libra");
                    System.out.println("""
                            Sifat anda        :\s
                            \t> Kooperatif dan adil
                            \t> Ragu dan menghindari konfrontasi
                            \t> Mencari keseimbangan dan harmoni
                            \t> Konstan dalam mencari pengetahuan""");
                } else if ((tanggalLahir >= 23 && bulanLahir == 10) || (tanggalLahir <= 21 && bulanLahir == 11)) {
                    System.out.println("Anda berbintang   : Scorpip");
                    System.out.println("""
                            Sifat anda        :\s
                            \t> Berani dan banyak akal
                            \t> Gampang cemburu dan tertutup
                            \t> Bersemangat, berani, dan tegas
                            \t> Menghargai kejujuran dan menyimpan informasi dengan baik""");
                } else if ((tanggalLahir >= 21 && bulanLahir == 11) || (tanggalLahir <= 22 && bulanLahir == 12)) {
                    System.out.println("Anda berbintang   : Sagitarius");
                    System.out.println("""
                            Sifat anda        :\s
                            \t> Selera humor tinggi
                            \t> Tidak tersaring dan tidak sabar
                            \t> Extrovert, antusias, dan dinamis
                            \t> Setia terhadap pasangannya""");
                } else {
                    System.out.println("Anda berbintang   : Capricorn");
                    System.out.println("""
                            Sifat anda        :\s
                            \t> Bertanggung jawab, disiplin, dan dapat mengendalikan diri
                            \t> Sulit memaafkan
                            \t> Mandiri untuk mencapai tujuannya
                            \t> Berkomitmen dengan hubungannya""");
                }
            }
        }
    }
}

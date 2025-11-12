package Modul4_IfElse;

import java.util.Scanner;

import static java.lang.Math.pow;
import static java.lang.Math.sqrt;

public class Soal2 {
	public static void main(String[] args) {
		double x1, y1, x2, y2, x3, y3, titikA, titikB, titikC, A, B, C;
		Scanner inputData = new Scanner(System.in);

		System.out.println("| Menentukan jenis segitiga lewat absis dan ordinat |\n");

		System.out.print("Masukkan nilai absis 1   : ");
		x1 = inputData.nextDouble();
		System.out.print("Masukkan nilai ordinat 1 : ");
		y1 = inputData.nextDouble();

		System.out.print("Masukkan nilai absis 2   : ");
		x2 = inputData.nextDouble();
		System.out.print("Masukkan nilai ordinat 2 : ");
		y2 = inputData.nextDouble();

		System.out.print("Masukkan nilai absis 3   : ");
		x3 = inputData.nextDouble();
		System.out.print("Masukkan nilai ordinat 3 : ");
		y3 = inputData.nextDouble();

		// Perhitungan
		titikA = sqrt(pow(x2 - x1, 2) + pow(y2 - y1, 2));
		titikB = sqrt(pow(x3 - x2, 2) + pow(y3 - y2, 2));
		titikC = sqrt(pow(x3 - x1, 2) + pow(y3 - y1, 2));

		A = Math.pow(titikA, 2);
		B = Math.pow(titikB, 2);
		C = Math.pow(titikC, 2);

		if ((titikA == titikB) && (titikA == titikC)) {
			System.out.println("Jenis segitiga di atas adalah sama sisi.");
		} else if (
			(titikA == titikB) || (titikA == titikC) || (titikB == titikC)
		) { // Sama kaki
			System.out.println("Jenis segitiga di atas adalah sama kaki.");
		} else if ( // Pitagoras/siku-siku
			(A == (B + C)) || (B == (A + C)) || (C == (A + B))
		) {
			System.out.println("Jenis segitiga di atas adalah siku-siku.");
		} else { // Sembarang
			System.out.println("Jenis segitiga di atas adalah sembarang.");
		}
	}
}

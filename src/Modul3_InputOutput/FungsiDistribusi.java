package Modul3_InputOutput;

import java.util.Scanner;

public class FungsiDistribusi {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		double x;
		double miu;
		double sigma;

		System.out.print("x\t\t: "); x = input.nextDouble();
		System.out.print("miu\t\t: "); miu = input.nextDouble();
		System.out.print("sigma\t: "); sigma = input.nextDouble();

		double a = (1.0 / (sigma * Math.sqrt(2 * Math.PI)));
		double b = -1.0/2;
		double c = (x - miu) / sigma;

		double fx = a * Math.pow(Math.E, b * Math.pow(c, 2));

		System.out.println("Hasil = " + fx);
	}
}

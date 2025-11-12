package _StudiKasus27Okt2022;

import java.util.Scanner;
public class Soal1ver2 {
    public static void main(String[] args) {
        String savedUsername = "90210", savedPassword = "12345";
        String username, password;
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan username : "); username = in.nextLine();
        System.out.print("Masukkan password : "); password = in.nextLine();
        if (password.length() == 5) {
            if (username.equals(savedUsername) && password.equals(savedPassword)) {
                System.out.println("Login BERHASIL");
            } else {
                System.out.println("Login GAGAL");
            }
        } else {
            System.out.println("Login GAGAL");
        }
    }
}

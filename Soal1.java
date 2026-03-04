package com.mycompany.tugas3pbo;
import java.util.Scanner;
public class Soal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai n (>=1): ");
        int n = input.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print(i + ", ");
        }

        input.close();
    }
}

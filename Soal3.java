package com.mycompany.tugas3pbo;
import java.util.Scanner;
public class Soal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai n (>=0): ");
        int n = input.nextInt();

        int hasil = 1;

        System.out.print(n + "! = ");

        if (n == 0) {
            System.out.print("1 = 1");
        } else {
            for (int i = n; i >= 1; i--) {
                hasil *= i;
                System.out.print(i);
                if (i > 1) {
                    System.out.print("*");
                }
            }
            System.out.println(" = " + hasil);
        }

        input.close();
    }
} 


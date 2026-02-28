package com.java.codingquestions.level3;

import java.util.Scanner;

public class FactorsOfNumber {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Factors Of : ");
        int num = scanner.nextInt();
        System.out.println(" Factors of Number :-");
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                System.out.print(i+ " ");

            }
        }
    }
}

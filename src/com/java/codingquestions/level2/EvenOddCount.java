package com.java.codingquestions.level2;

import java.util.Scanner;

public class EvenOddCount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int num = scanner.nextInt();
        int evencount = 0;
        int oddcount = 0;
        int digit;

        while (num > 0) {
            digit = num % 10;
            if (digit % 2 == 0) {
                evencount++;
            } else {
                oddcount++;
            }
            num = num / 10;
        }

        System.out.println("Even count : "+evencount);
        System.out.println("Odd Count : "+oddcount);
        scanner.close();
    }
}

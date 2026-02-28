package com.java.codingquestions.level2;

import java.util.Scanner;

public class SumOfDigits {
   public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number : ");
        int num = scanner.nextInt();
        int sum=0;
        int rem;
        while (0 < num) {
            rem = num%10;
            sum = sum+rem;
            num =num/10;
        }
        System.out.println("Sum OF Digits : "  +sum);
       scanner.close();
    }
}

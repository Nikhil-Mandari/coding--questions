package com.java.codingquestions.level2;

import java.util.Scanner;

public class ReverseofNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number : ");
        int num = scanner.nextInt();
        int reverse = 0;
        int digit;
        while (num > 0) {
            digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }

        System.out.println("Reverse of Number : "+reverse);
    }
}



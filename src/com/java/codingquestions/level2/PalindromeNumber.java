package com.java.codingquestions.level2;

import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number : ");
        int num = scanner.nextInt();
        int original = num;
        int reverse = 0;
        int digit;
        while (num > 0) {
            digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }
        if (original == reverse){
            System.out.println("\nIt is a palindrome number.\n");}
        else{
            System.out.println("\nIt is not a palindrome number\n");

        }
        scanner.close();
    }
}


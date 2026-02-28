package com.java.codingquestions.level2;

import java.util.Scanner;

public class LargestDigitFinder {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number : ");
        int num = scanner.nextInt();

        int maxDigit = 0;
        int digit ;

        while (num > 0){
            digit = num % 10;

           if (digit > maxDigit) {
            maxDigit =  digit;
           }
        num = num / 10;
    }
        System.out.println("Largest Digit: "+maxDigit);
        scanner.close();
    }
}

package com.java.codingquestions.level2;

import java.util.Scanner;

public class PrimeNumbersInNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number : ");
        int number = scanner.nextInt();
        int count = 0;
        int primecount = 0;
        int reminder;
        while (number > 0) {
            reminder = number % 10;
            if (reminder == 2 || reminder == 3 || reminder == 5 || reminder == 7){
                primecount++;
            }
            number = number / 10;
    }

        System.out.println("Prime Count in a Number :"+ primecount);
            scanner.close();

        }
    }




package com.java.codingquestions.level3;

import java.util.Scanner;

public class PerfectNumberCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the Number : ");
        int number = scanner.nextInt();
        int sum = 0;


        for (int i = 1 ; i < number ; i++) {
            if (number % i == 0) {
                sum = sum + i;
            }
        }

        if (number == sum){
            System.out.println("Perfect number");}
        else {
            System.out.println("Not a Perfect Number");

        }
        scanner.close();
    }
}

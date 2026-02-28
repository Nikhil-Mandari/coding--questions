package com.java.codingquestions.level3;

import java.util.Scanner;

public class FactorialOfNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Factorial of Number u Need: ");
        int num = scanner.nextInt();
        int sum = 1;
        int resutl =1;

        for (int i = num ; i >= 1 ; --i)
        {
            sum = (resutl * i);
            resutl = sum;
        }
        System.out.println("Factorial of Number : "+resutl);
        scanner.close();
    }
}

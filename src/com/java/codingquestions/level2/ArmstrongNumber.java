package com.java.codingquestions.level2;

import java.util.Scanner;

public class ArmstrongNumber {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the Number : ");
        int num = scanner.nextInt();
        int original = num;
        double sum = 0;
        int count = 0;
        int temp = num;
        int digit= 0;
        while (temp > 0){
            temp = temp / 10;
            count = count + 1;
        }
       while (num > 0) {
           digit = num % 10;
           sum = sum + Math.pow(digit, count);
           num = num / 10;
       }
       if (original == sum) {
           System.out.println(" \"It is an Armstrong number");
       }else{
           System.out.println(" \"It is not an Armstrong number");
       }
        scanner.close();
    }
}

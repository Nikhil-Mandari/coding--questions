package com.java.codingquestions.level3;

import java.util.Scanner;

public class StrongNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number : ");
        int number = scanner.nextInt();
        int original = number;
        int sum = 0;
        int digit;
        while (number > 0 ){
            int fact=1;
            digit = number % 10;
            for (int i = digit ; i >= 1 ; --i) {
                fact = (fact * i);
            }
            sum = sum + fact;
            number = number/10;
        }
       if (original == sum){
           System.out.println("Strong Number");
       }
       else {
           System.out.println("Not a Strong Number");
       }

    }
}

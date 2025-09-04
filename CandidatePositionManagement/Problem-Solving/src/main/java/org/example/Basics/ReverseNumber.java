package org.example.Basics;

public class ReverseNumber {

    public static void main(String[] args){

        int num = 12345;
        int original = num;

        int reverse = 0;
        boolean isNegative = num < 0;

        if (isNegative){
            num = -num;
        }

        while (num != 0){
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }

        if (isNegative){
            reverse = -reverse;
        }

        System.out.println("Original Number: " + original);
        System.out.println("Reversed Number: " + reverse);

    }
}

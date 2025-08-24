package com.xworkz.armstrongnumber;

public class ArmstrongNumber {
    public static void main(String[] args) {
        int num = 20;
        int originalNum = num;
        int sum = 0;

        int digits = String.valueOf(num).length();


        int temp = num;

        while (temp > 0) {
            int digit = temp % 10;
            sum += Math.pow(digit, digits);
            temp /= 10;
        }

        if (sum == originalNum) {
            System.out.println(originalNum + " is an Armstrong Number.");
        } else {
            System.out.println(originalNum + " is not an Armstrong Number.");
        }
    }
}

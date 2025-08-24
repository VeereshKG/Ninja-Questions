package com.xworkz.swap;

public class SwapNumbers {
    public static void main(String[] args) {
        int a = 3;
        int b = 5;

        System.out.println("before swaping ");
        System.out.println("a is "+a);
        System.out.println("b is "+b);

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("after swaping ");
        System.out.println("a is "+a);
        System.out.println("b is "+b);
    }
}

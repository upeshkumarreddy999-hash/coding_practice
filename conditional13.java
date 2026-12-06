//Write a Java program to check whether a number is positive and even.

import java.util.Scanner;

class task8 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number:");
        int number = sc.nextInt();
        if (number > 0) {
            if (number % 2 == 0) {
                System.out.println("number is even ");
            } else {
                System.out.println("number is positive but not even");
            }
        } else {
            System.out.println("number is not positive");
        }

    }

}


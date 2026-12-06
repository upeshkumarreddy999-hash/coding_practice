// Write a Java program to display the day name using a number from 1 to 7.

import java.util.Scanner;

class task10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the day :");
        int day = sc.nextInt();
        switch (day) {
            case 1:
                System.out.println("monday");
                break;
            case 2:
                System.out.println("tuesday");
                break;
            case 3:
                System.out.println("wedesday");
                break;
            case 4:
                System.out.println("thuesday");
                break;
            case 5:
                System.out.println("friday");
                break;
            case 6:
                System.out.println("saturday");
                break;
            case 7:
                System.out.println("sunday");
                break;
        default:
        System.out.println("pleas enter right value!");
        }

    }
}


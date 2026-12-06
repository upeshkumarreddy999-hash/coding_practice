
import java.util.Scanner;

//Write a Java program to check whether a number is a two-digit number or not.
class task7{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number :");
        int num =sc.nextInt();
        if (num >= 10 && num <= 99 || num <= -9 && num >=-99) {
            System.out.println("number "+ num +" is two digit number");
            
        }else{
            System.out.println("number "+ num +" is not two digit number");
        }
    }
}
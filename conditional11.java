//Write a Java program to check whether a character is a lowercase letter.
import java.util.Scanner;
class task6{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a value:");
        char ch =sc.next().charAt(0);
        if(ch >='a' && ch <= 'z'){
            System.out.println("the character is a lowercase");
        }
        else{
            System.out.println("the character is not lowercase");
        }




    }
}
//Write a Java program to check whether a number is positive.
import java.util.Scanner;
class task1{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter a number:");
        int number=sc.nextInt();
        if(number>0){
            System.out.println("it is a positive number");
        }
        else{
            System.out.println("it is a negetive number");
        }
    }
    
}
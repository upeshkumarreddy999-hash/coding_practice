//Write a Java program to calculate an electricity bill based on the number of units consumed using different unit ranges.

import java.util.Scanner;

public class electricitybill {
    /* 

    public static void main(String[] args) {
        //100=1.50
        //200=2.50
        //300=3.50
        //400=5.00
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no.of units");
        int units = sc.nextInt();
        double bill;
        if (units < 0) {
            System.out.println("it deafult value");
        } else if (units <= 100) {
            bill = (100 * 1.50);
            System.out.println("the eclectricity units is :" + bill);
        } else if (units <= 200) {
            bill = ((100 * 1.50) + ((units - 100) * 2.50));
            System.out.println("the electricity units is:" + bill);
        } else if (units <= 300) {
            bill = ((100 * 1.50) + (100 * 2.50) + ((units - 200) * 3.50));
            System.out.println("the electricity units is:" + bill);
        } else if(units <=400){
            bill=(100*1.50)+(100*2.50)+(100*3.50)+((units-300)*500);
            System.out.println("the electricity units is :"+bill);
            }
        else{
            System.out.println("it is not a currect enter currect value!");
        }
            sc.close();
    }}          */





    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Purchase Amount: ");
        double amount = sc.nextDouble();

        double discount = 0;

        if (amount < 0) {
            System.out.println("Invalid Purchase Amount");
        }
        else if (amount >= 10000) {
            discount = amount * 20 / 100;
        }
        else if (amount >= 5000) {
            discount = amount * 10 / 100;
        }
        else if (amount >= 1000) {
            discount = amount * 5 / 100;
        }
        else {
            discount = 0;
        }

        if (amount >= 0) {
            double finalAmount = amount - discount;

            System.out.println("Purchase Amount: " + amount);
            System.out.println("Discount: " + discount);
            System.out.println("Final Amount: " + finalAmount);
        }

        sc.close();
    }
}




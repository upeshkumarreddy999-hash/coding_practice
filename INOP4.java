

/*Level 5 – Multiple Inputs and Combined Programs (Tasks 34–40)
Concepts: Multiple inputs, different data types, output formatting.
No.	Task
34	Take two numbers and calculate addition, subtraction, multiplication, and division.
35	Take student ID, name, age, and marks and display all details.
36	Take employee ID, employee name, salary, and department and display an employee report.
37	Take product ID, product name, price, and quantity. Calculate total price.
38	Take five subject marks and calculate total and average.
39	Take length and width of a rectangle and calculate its area and perimeter.
40	Take principal, rate, and time and calculate simple interest.*/

import java.util.Scanner;

public class INOP4 {

    public static void main(String[] args) {
      /**   Scanner sc = new Scanner(System.in);
        System.out.println("enter a value:");
        byte a = sc.nextByte();
        sc.nextLine();
        int a1= a;

        System.out.println("enter b value:");
        float b = sc.nextInt();
        sc.nextLine();
        int b1=(int) b;

        System.out.println("enter c value:");
        short c = sc.nextShort();
        sc.nextLine();
        int c1=c;

        System.out.println("enter d value:");
        long d = sc.nextLong();
        int d1= (int) d;

        System.out.println("enter e value:");
        float e = sc.nextFloat();
         int e1=(int) e;
 
        int total = a1+ b1 + c1 + d1 + e1;
        float avg = a1 + b1 + c1 + d1 + e1 / 5;

        System.out.println("total:" + total);
        System.out.println("avg:" + avg);
        */

        //Take length and width of a rectangle and calculate its area and perimeter.
  

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Length:");
        double length = sc.nextDouble();

        System.out.println("Enter Width:");
        double width = sc.nextDouble();

        double area = length * width;

        double perimeter = 2 * (length + width);

        System.out.println("Area: " + area);
        System.out.println("Perimeter: " + perimeter);

    
        sc.close();
    }
}

//Take length and width of a rectangle and calculate its area and perimeter.
/*Scanner sc = new Scanner(System.in);

        System.out.println("Enter Principal:");
        double principal = sc.nextDouble();

        System.out.println("Enter Rate:");
        double rate = sc.nextDouble();

        System.out.println("Enter Time:");
        double time = sc.nextDouble();

        double simpleInterest = (principal * rate * time) / 100;

        System.out.println("Simple Interest: " + simpleInterest);

        sc.close();*/

    

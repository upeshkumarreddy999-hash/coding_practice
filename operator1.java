
import java.util.Scanner;

/*Level 1: Arithmetic Operators (1–15)
Beginner
No.	Task
1	Declare two integer variables and perform addition.
2	Declare two numbers and perform subtraction.
3	Declare two numbers and perform multiplication.
4	Declare two numbers and perform division.
5	Find the remainder of two numbers using %.
6	Take two numbers from the user and perform all five arithmetic operations.
7	Take the length and width of a rectangle and calculate its area.
8	Take the length and width of a rectangle and calculate its perimeter.

9	Take the side of a square and calculate its area and perimeter.
10	Take the radius of a circle and calculate its area.
11	Take principal, rate and time and calculate simple interest.
12	Take three numbers and calculate their average.
13	Take a number and calculate its square and cube.
14	Take two numbers and calculate the quotient and remainder.
15	Take the total number of days and convert them into years, weeks and days.*/
public class operator1 {

    public static void main(String[] args) {
        //Take the side of a square and calculate its area and perimeter.
        Scanner sc = new Scanner(System.in);

        System.out.println("enter side1 value:");
        double side = sc.nextDouble();
        sc.nextLine();
        double area = side * side;// formula side*side2
        double perimeter = 4 * side;
        System.out.println("area:" + area);
        System.out.println("perimeter:" + perimeter);

        //Take the total number of days and convert them into years, weeks and days
        Scanner sc2 = new Scanner(System.in);
        System.out.println("enter total number of days :");
        int totaldays = sc2.nextInt();
        int years = totaldays / 365;
        int remainingdays = totaldays % 365;
        int weeks = remainingdays / 7;
        int days = remainingdays % 7;
        System.out.println("years:" + years);
        System.out.println("remainingdays:" + remainingdays);
        System.out.println("weeks:" + weeks);
        System.out.println("days:" + days);

        //	Calculate the final value after performing multiple compound assignments.
        Scanner ss = new Scanner(System.in);
        System.out.println("enter a value:");
        int a = ss.nextInt();
        a = +a;

        System.out.println("enter b value:");
        float b = ss.nextFloat();
        b = +b;

        System.out.println("enter c value:");
        double c = ss.nextDouble();
        c = +c;

        System.out.println("enter d value:");
        long d = ss.nextLong();
        d += d;

        System.out.println("enter e value:");
        byte e = ss.nextByte();
        e += e;

        System.out.println("A:"+a);
        System.out.println("B:"+b);
        System.out.println("C:"+c);
        System.out.println("D:"+d);
        System.out.println("E:"+e);

        double total=a+b+c+d+e;
        double avg=a+b+c+d+e;
        System.out.println("total:"+total);
        System.out.println("average:"+avg);
        
    }
}


import java.util.Scanner;

/*Level 4: Logical Operators (36–45)
36. Check whether a number is between 10 and 50 using &&.
37. Check whether a number is divisible by both 2 and 3.
38. Check whether a number is divisible by either 5 or 10 using ||.
39. Check whether a person is eligible based on age and marks.
40. Check whether a student passed both subjects using &&.
41. Check whether a student passed at least one of two subjects using ||.
42. Take a boolean value and reverse it using !.
43. Check whether a number is positive and even.
44. Check whether a number is negative or odd.
45. Take age and salary and check two conditions together using logical operators.*/

public class operator2 {

    public static void main(String[] args)
     {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a value:");
        int a = sc.nextInt();
        System.out.println("enter b value:");
        int b = sc.nextInt();
        if(a >= 10 && b <= 50)
        {
            System.out.println("the number between 10 and 50");
        }
        else{
            System.out.println("the number is not between 10 and 50");

        }

    }

}

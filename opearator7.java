
import java.util.Scanner;

/*//2. Find whether a number is zero, positive or negative using nested ternary operators.  */
public class opearator7 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number:");
        int number = sc.nextInt();
       

        String result=(number>0)?"positive" : (number<0)?"negative":"zero";

        System.out.println(result);
    }

}

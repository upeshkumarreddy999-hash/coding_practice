
import java.util.Scanner;

/*4. Variable Assignment
Declare an integer variable number with value 10. Change its value to 50 and print the updated value.*/
public class variables5 {

    public static void main(String[] args) {
        int number = 10;
        System.out.println("beforeing changeing number:" + number);
        number = 50;
        System.out.println("after changeing number:" + number);

        /*5. Calculate Sum
Create two integer variables a = 20 and b = 30. Calculate and print their sum.*/
        int a = 20;
        int b = 30;
        int sum = a + b;
        System.out.println("sum");
        /*6. Calculate Average
Create three variables to store marks in three subjects. Calculate and print the average.*/
        int s1, s2, s3;

        Scanner sc = new Scanner(System.in);
        System.out.println("enter subject 1:");
        s1 = sc.nextInt();
        System.out.println("enter subject 2:");
        s2 = sc.nextInt();
        System.out.println("enter subject 3:");
        s3 = sc.nextInt();
        float avg = s1 + s2 + s3 / 3;
        System.out.println("average of three subjects is :" + avg);

        /*7. Swap Two Variables
Create two integer variables and exchange their values using a temporary variable.*/
        int u;
        int h;
        System.out.println("enter u value:");
        u = sc.nextInt();
        System.out.println("enter h value:");
        h = sc.nextInt();
        System.out.println("before swaping u:" + u);
        System.out.println("after swaping h:" + h);
        int temp = u;
        u = h;
        h = temp;
        System.out.println("after swaping u:" + u);
        System.out.println("after swaping h:" + h);

    }

}

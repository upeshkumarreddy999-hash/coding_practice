// Perform arithmetic operations using an operator 

import java.util.Scanner;

public class conditional16 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a value:");
        int a = sc.nextInt();

        System.out.println("enter the operations(+,-,*,/,%)");
        char operator = sc.next().charAt(0);

        System.out.println("enter b value:");
        int b = sc.nextInt();

        switch (operator) {
            case '+':
                System.out.println("addition:" + (a + b));
                break;
            case '-':
                System.out.println("substratction:" + (a - b));
                break;
            case '*':
                System.out.println("multiplication:" + (a * b));
                break;
            case '/':
                if (b != 0) {
                    System.out.println("division:" + (a / b));
                } else {
                    System.out.println("the given condtion is not vaild");
                }
                break;
            case '%':
                if (b != 0) {
                    System.out.println("reminder:" + (a % b));
                } else {
                    System.out.println("the given value is not vaild ");
                }
                break;
            default:
                System.out.println("enter currect value!");
        }

    }
}

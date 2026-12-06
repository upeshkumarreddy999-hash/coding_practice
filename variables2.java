
import java.util.Scanner;

/*1. Declare a Variable
Declare an integer variable age and print its value.*/
class variables2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age;
        String name;
        System.out.println("enter your age:");
        age = sc.nextInt();
        System.out.println("enter your name:");
        name = sc.nextLine();
        System.out.println("the student age :" + age);
        System.out.println("my name is:" + name);
    }
}

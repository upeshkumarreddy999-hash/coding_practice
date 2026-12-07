
/** Take 10 String Elements from User and Store Them in an Array
 * Question: Write a Java program to take 10 names from the user, store them in a String array, and display all names.
 * Requirements:
 * 1. Create a Scanner object.
 * 2. Create a String array of size 10.
 * 3. Use a for loop to take 10 names.
 * 4. Store each name in the array.
 * 5. Use another for loop to display all names. */
import java.util.Scanner;

public class array8 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array : ");
        int n = sc.nextInt();

        String name[] = new String[n];

        System.out.println("enter" + n + "names");

        for (int i = 0; i < n; i++) {
            name[n] = sc.nextLine();
        }
        System.out.println("dispalying details");
        for (int i = 0; i < n; i++) {
            System.out.println(name[i]);
        }

        sc.close();

    }

}

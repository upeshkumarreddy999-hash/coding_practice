
import java.util.Scanner;
//Initialize an array with even numbers 

public class array7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Step 1: Create array size
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        // Step 2: Declare array
        int[] arr = new int[n];

        // Step 3: Take input from user
        System.out.println("Enter " + n + " elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Step 4: Display array elements
        System.out.println("Array elements are:");

        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }

        sc.close();
    }
}

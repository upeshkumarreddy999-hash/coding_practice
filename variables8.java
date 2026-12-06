
import java.util.Scanner;

/*10. Instance Variables
Create a Student class with:
- studentId
- studentName
- department
Create two objects and assign different values to each object by takeing user inputs.
 */
public class variables8 {

    // Instance Variables
    int studentId;
    String studentName;
    String department;

    // Method to take user input
    void getDetails(Scanner sc) {

        System.out.println("Enter Student ID:");
        studentId = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Student Name:");
        studentName = sc.nextLine();

        System.out.println("Enter Department:");
        department = sc.nextLine();
    }

    // Method to display student details
    void display() {

        System.out.println("\nStudent ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Department: " + department);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Creating two objects
        variables8 s1 = new variables8();
        variables8 s2 = new variables8();

        // Taking input for first object
        System.out.println("Enter First Student Details:");
        s1.getDetails(sc);

        // Taking input for second object
        System.out.println("\nEnter Second Student Details:");
        s2.getDetails(sc);

        // Displaying details
        System.out.println("\nFirst Student Details:");
        s1.display();

        System.out.println("\nSecond Student Details:");
        s2.display();

        sc.close();
    }
}

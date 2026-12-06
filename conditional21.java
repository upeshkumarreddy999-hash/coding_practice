/*give a task on yaild key word in modern switch
Java Practice Task: Yield Keyword in Modern Switch
Interview Practice – Beginner to Intermediate
Task: Calculate the Electricity Bill Using Modern Switch Expression and yield Keyword.
Problem Statement
Write a Java program to calculate an electricity bill based on the user's selected customer type using a modern switch expression and yield keyword.
Requirements
Take electricity units from the user.
Take customer type as input:
1 – Residential
2 – Commercial
3 – Industrial
Use a modern switch expression.
Use yield to return the calculated bill from each case block.\
Use default for invalid customer types.
Billing Rates
Customer type
Rate per unit
Residential
₹5
Commercial
₹8
Industrial
₹12*/

import java.util.Scanner;
public class conditional21 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter customer type (1-Residential, 2-Commercial, 3-Industrial): ");
        int customerType = sc.nextInt();

        System.out.print("Enter electricity units: ");
        int units = sc.nextInt();

        int bill = switch (customerType) {

            case 1 -> {
                System.out.println("Customer Type: Residential");
                yield units * 5;
            }

            case 2 -> {
                System.out.println("Customer Type: Commercial");
                yield units * 8;
            }

            case 3 -> {
                System.out.println("Customer Type: Industrial");
                yield units * 12;
            }

            default -> {
                System.out.println("Invalid Customer Type!");
                yield -1;
            }
        };

        if (bill != -1) {
            System.out.println("Total Electricity Bill: Rs." + bill);
        }

        sc.close();
    }
}

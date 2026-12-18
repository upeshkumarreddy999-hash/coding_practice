//37. Write a Java program to check login credentials using a username and password. 

import java.util.Scanner;

public class conditional24 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String currectusername = "upesh";
        String currectpassword = "upesh@369";
        System.out.println("enter the username :");
        String username = sc.nextLine();
        System.out.println("enter the password :");
        String password = sc.nextLine();
           if (!username.equals(currectusername))
            {
                System.out.println("incorrect username");
            } 
            else if(!password.equals(currectpassword))
            {
                System.out.println("incorrect password");
            }
         else {
            System.out.println("login successfull");
        }
    }
}

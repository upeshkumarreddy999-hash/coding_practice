//Write a Java program to check whether a character is an alphabet and
//  then identify whether it is uppercase or lowercase.
import java.util.Scanner;
public class alphabet {
  public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
      System.out.println("enter alphabet :");
      char ch =sc.next().charAt(0);
      if ((ch >= 'A' && ch <= 'Z')||(ch >='a' && ch<='z')) {
        System.out.println(ch+"is alphabet");
        if (ch >= 'A' && ch<='Z') {
            System.out.println(ch+"  is uppercase letter"); 
        }else{
            System.out.println(ch+"is alowecase letter");
        }
          
      }
      else{
        System.out.println(ch+"is not alpshbet");
      }
  }    
}

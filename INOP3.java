import java.util.Scanner;
/*Level 4 – Different Data Type Inputs (Tasks 25–33)
Concepts: nextFloat(), nextDouble(), nextLong(), nextShort(), nextByte(), nextBoolean().
No.	Task
25	Take a float value and display it.
26	Take a double value and display it.
27	Take a long value and display it.
28	Take a short value and display it.
29	Take a byte value and display it.
30	Take a boolean value and display it.
31	Take a character from the user and display it using charAt(0).
32	Take student marks as float and display them.
33	Take product price as double and quantity as int, then display both.*/
public class INOP3 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter a boolean value:");
        boolean is_tree =sc.nextBoolean();
        sc.nextLine();
        System.out.println("enter another boolean value:");
        boolean not_tree =sc.nextBoolean();
        System.out.println("yes this value is boolean:"+is_tree);
        System.out.println("no not a boolean value:"+not_tree);
        sc.close();

        Scanner sc2=new Scanner(System.in);
        System.out.println("enter a character value:");
        String cha =sc2.nextLine();//it taks the in put from user
        char ch=cha.charAt(0);// it store only one character 
        System.out.println();




        

    }
    
}

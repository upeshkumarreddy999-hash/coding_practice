import java.util.Scanner;
/*Level 3 – Basic Scanner Input (Tasks 15–24)
Concepts: Scanner, nextInt(), next(), nextLine().
No.	Task
15	Take an integer from the user and display it.
16	Take your age as input and display it.
17	Take your name using next() and display it.
18	Take your full name using nextLine() and display it.
19	Take two integer numbers and display both.
20	Take three numbers and display their sum.
21	Take your first name and last name separately and display your full name.
22	Take your college name with spaces and display it.
23	Take your city and state as input and display them.
24	Take a sentence from the user and display its length using length().*/
public class INPO2{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter interger value:");
        int user=sc.nextInt();
        System.out.println("the interger value is:"+user);

        System.out.println("enter your age :");
        int age =sc.nextInt();
        System.out.println("my age is:"+age);

        String firstname ="upesh";
        String lastname="reddy";
        System.out.println(firstname+" "+lastname);
         Scanner sc1=new Scanner(System.in);
        System.out.println("enter a sentence:");
        String sentence=sc1.nextLine();

        int length=sentence.length();
        System.out.println("length of string:"+length);  
        
        System.out.println("enter your name:");
        String name3 =sc.next();
        System.out.println("my name is:"+name3);




    }


}
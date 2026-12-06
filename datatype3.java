/*4. Implicit Type Conversion – 8 Tasks
Concept: Smaller compatible data type → Larger compatible data type.

Java automatically converts the value.
No.	Task
26	Convert byte into short.
27	Convert short into int.
28	Convert int into long.
29	Convert long into float.
30	Convert float into double.
31	Convert char into int and print its Unicode value.
32	Convert int into double and print the result.
33	Convert byte into double using implicit conversion.*/
public class datatype3 {
    public static void main(String[] args) {

        byte a = 10;
        short b =a;
        System.out.println("a:"+a);
        System.out.println("b:"+b);

        short age = 20;
        int age2= age;
        System.out.println("age2:"+age2);

        long c1=100;
        float c2= c1;
        System.out.println("c2:"+c2);

        char letter ='c';
        int Unicode= (int) letter;
        System.out.println("letter:"+Unicode);

        byte age4 =100;
        double age5= age;

        System.out.println("age5:"+age5);
        
        //	Convert double percentage into int and print both values.

           double persentage = 10000.0;
           int persent2=(int) persentage;
           System.out.println("persent2:"+persent2);

           //	Store a character grade and convert it into its integer Unicode value.
           char grade ='a';
           int Unicode2=(int) grade;
           System.out.println("unicode:"+Unicode2);

    }
    
}

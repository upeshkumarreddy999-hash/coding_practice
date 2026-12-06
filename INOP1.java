/*Level 1 – Basic Output Methods (Tasks 1–8)
Concepts: print(), println(), printf(), Escape Sequences.
No.	Task
1	Print Hello World using println().
2	Print your name, age, and city using println().
3	Print your first name and last name on the same line using print().
4	Display your name, college name, and department using separate lines.
5	Print two numbers on the same line using print().
6	Display student details using printf().
7	Print your name, age, and marks using appropriate format specifiers.
8	Display a student report using \n, \t, and quotation marks.*/
public class INOP1 {
    public static void main(String[] args) {
        String name ="Hello World";
     System.out.println("enter a name:"+name);

     String name1="upesh";
     int age =20;
     String city="tirupathi";
     System.out.println("my name is :"+name1);
     System.out.println("my age is :"+age);
     System.out.println("my city is :"+city);

     String firstname="upesh";
     String lastname="Reddy";
     System.out.print(firstname+lastname);

     String myname="upesh";
     String college="mtiet";
     String department="csd";
     System.out.println("my name is:"+myname);
     System.out.println("my college is:"+college);
     System.out.println("my departemnt is :"+department);
      
     int a=10;
     int b=20;
     System.out.print(a+"+"+b);

     String name2="upesh";
     String department2="csd";
     System.out.printf("student name is %s"+name2);
     System.out.println("stusent department is %s "+department2);

     
        
    }
    
}

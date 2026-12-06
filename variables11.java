/*12. Instance vs Static Variables
Create a Student class containing:
- Instance variable: studentName
- Static variable: collegeName
Create two objects and display both variables.*/

public class variables11 {
    String studentName;
    static String collegename="mtieat";
    public static void main(String[] args) 
    {
       variables11 s1=new variables11();
       variables11 s2=new variables11();

       s1.studentName="upesh";
      System.out.println("studentnname:"+s1.studentName); 
      s2.studentName="navya";
      System.out.println("studentnname:"+s2.studentName);
      System.out.println(s1.collegename);
      System.out.println(s2.collegename);
        
    }
    
}

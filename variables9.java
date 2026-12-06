/*10. Instance Variables
Create a Student class with:
- studentId
- studentName
- department
Create two objects and assign different values to each object.
 */
public class variables9 {
    int studentid;
    String studentname;
    String department;
    public static void main(String[] args) {
        variables8 s1=new variables8();
        variables8 s2=new variables8();


        s1.studentId=200238;
        s1.studentName="upesh";
        s1.department="csd";

        s2.studentId=200236;
        s2.studentName="navya";
        s2.department="cse-ai";

        System.out.println("student1 id:"+s1.studentId);
        System.out.println("student1 name:"+s1.studentName);
        System.out.println("student1 department:"+s1.department);
        System.out.println("student2 id:"+s2.studentId);
        System.out.println("student2 name:"+s2.studentName);
        System.out.println("student department:"+s2.department);


    


        
    }
    
}

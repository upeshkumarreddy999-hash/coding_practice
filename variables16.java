

/*System – Using All Three Variables
Practical Java Task
 Beginner Level


Objective: Create one Java program using Local, Instance, and Static variables together.
Scenario
A college wants to store student details and display their information.
Requirements
1. Create a class called Student.
2. Declare these instance variables:
   - studentId
   - studentName
   - department
3. Declare one static variable:
   - collegeName = "ABC College"
4. Create a method called displayDetails().
5. Inside the method, declare one local variable:
   - marks = 90
6. Display all student details.
7. Inside main(), create three student objects.
8. Assign different values to each object.
9. Call displayDetails() for all three objects.*/
public class variables16 {

    int studentid;
    String studentname;
    String department;
    static String collegename = "abc college";

    void displaydetails() {
        System.out.println("studentid:" + studentid);
        System.out.println("studentname:" + studentname);
        System.out.println("departmrnt:" + department);
        String name = "navya";
        System.out.println("name:" + name);
        System.out.println("collegename:"+variables16.collegename);
        System.out.println("\n");
    }

    public static void main(String[] args) {
        variables16 sc1 = new variables16();
        variables16 sc2 = new variables16();
        variables16 sc3 = new variables16();

        sc1.studentid = 1234;
        sc1.studentname = "upesh";
        sc1.department = "csd";

        sc2.studentid = 12345;
        sc2.studentname = "navya";
        sc2.department = "cse";

        sc3.studentid = 12345;
        sc3.studentname = "archana";
        sc3.department = "cse-ai";

        sc1.displaydetails();
        sc2.displaydetails();
        sc3.displaydetails();

    }

}

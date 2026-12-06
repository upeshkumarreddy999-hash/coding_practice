

/*2. Primitive Data Types – Combination Tasks
No.	Task
9	Create a program using all 8 primitive data types and print their values.
10	Create student details using int, String, char, double and boolean.
11	Create employee details using int, long, float, double and char.
12	Create a product record using int, String, double and boolean.
13	Declare two int variables and perform addition.
14	Declare two float variables and perform multiplication.
15	Store your age in byte and your student ID in int. Print both.*/
 /*3. String Data Type – 10 Tasks
No.	Task
16	Declare a String variable to store your name.
17	Store your college name and print it.
18	Store your full name and department. Print both.
19	Join your first name and last name using concatenation.
20	Find the length of a String using length().
21	Convert a String into uppercase using toUpperCase().
22	Convert a String into lowercase using toLowerCase().
23	Compare two Strings using equals().
24	Check whether a String contains a particular word using contains().
25	Extract a part of a String using substring().*/
public class datatype2 {

    public static void main(String[] args) {
        String firstname = "upesh";
        String lastname = "Reddy";
        System.out.println(firstname + " " + lastname);

        // length of the string
        String name = "Java Programming";

        int length = name.length();
        System.out.println("length:" + length);
        String Uppercase =name.toUpperCase();
        String Lowercase =name.toLowerCase();
        System.out.println("uppercase:"+Uppercase);
        System.out.println("lowercase:"+Lowercase);

        String name1 = "navya";
        String name2="archana";

        boolean equals= name1.equals(name2);
        System.out.println("equals:"+equals);




        

    }

}

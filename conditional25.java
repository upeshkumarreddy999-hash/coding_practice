/*🔥 Java Hard Coding Challenge: Character Analyzer
Question:

Write a Java program that takes three characters and 
checks whether all three are uppercase alphabets, lowercase alphabets, digits, 
special characters, or mixed characters. Also, determine whether the characters 
are sequential or non-sequential using char, if-else, comparison operators,
 logical operators (&&, ||, !), and character arithmetic.
  Do not use loops, arrays, or built-in character-checking methods.

Sample Outputs

Sample 1:

Input: A B C
Output:
Uppercase Alphabets
Sequential Characters


Sample 2:

Input: a b c
Output:
Lowercase Alphabets
Sequential Characters


Sample 3:

Input: 1 2 3
Output:
Digits
Sequential Characters


Sample 4:

Input: A C E
Output:
Uppercase Alphabets
Not Sequential Characters


Sample 5:

Input: a c e
Output:
Lowercase Alphabets
Not Sequential Characters


Sample 6:

Input: 1 3 5
Output:
Digits
Not Sequential Characters


Sample 7:

Input: @ # $
Output:
Special Characters
Not Sequential Characters


Sample 8:

Input: A 5 @
Output:
Mixed Characters
Not Sequential Characters


Sample 9:

Input: X Y Z
Output:
Uppercase Alphabets
Sequential Characters


Sample 10:

Input: 7 8 9
Output:
Digits
Sequential Characters

Rules:
Use only char variables.
Use if-else statements.
Use logical operators and comparison operators.
Use character arithmetic to check sequential characters.
Do not use loops, arrays, or built-in methods.
Display both character category and sequential status.

Challenge: Solve all 10 test cases using a single Java program.*/

import java.util.Scanner;

public class conditional25 {
    public static void main(String[] args) {
    /*uppercase alphabets, lowercase alphabets, digits, 
special characters, or mixed characters*/
Scanner sc =new Scanner(System.in);
System.out.println("enter the character 1 :");
char char1=sc.next().charAt(0);
System.out.println("enter the character 2 :");
char char2=sc.next().charAt(0);
System.out.println("enter the character 3 :");
char char3=sc.next().charAt(0);
if(char1>'A' && char1<'Z' ||char2>'A' && char2<'Z' ||char3>'A' && char3<'Z' ){
 System.out.println("output :"+ char1 + char2 +char3 );
 System.out.println("uppercase alphabets");
 System.out.println("special characters");
}
else if (char1>'a' && char1<'z' ||char2>'a' && char2<'z' ||char3>'a' && char3<'z')
{
 System.out.println("output :"+ char1 + char2 +char3 );
 System.out.println("Lowercase Alphabets");
 System.out.println("special characters"); 
}
else if(char1>'0' && char1<'9' ||char2>'0' && char2<'9' ||char3>'0' && char3<'9')
{
System.out.println("output :"+ char1 + char2 +char3 );
 System.out.println("Digits");
 System.out.println("Not Sequential Characters"); 
}
else if(char1 == char1+1 ||char2 == char2+1|| char3 == char3+1)
{
System.out.println("output :"+ char1 + char2 +char3 );
 System.out.println("Sequential Characters");
 System.out.println("Not Sequential Characters"); 
}
else{
    System.out.println("mixed characters");
}
}
}



/*Level 8: Ternary Operators (73–82)
73. Check whether a number is positive or negative using the ternary operator.
74. Check whether a number is even or odd using the ternary operator.
75. Find the greater of two numbers using the ternary operator.
76. Find the smaller of two numbers using the ternary operator.
77. Check whether a student passed or failed using the ternary operator.
78. Check whether a person is eligible to vote using the ternary operator.
79. Find the greatest of three numbers using nested ternary operators.
80. Check whether a year is a leap year using the ternary operator.
81. Assign a grade based on marks using nested ternary operators.
82. Find whether a number is zero, positive or negative using nested ternary operators.
*/
public class operator6{
    public static void main(String[] args) {
       /*  int a=1;
        String number=(a > 0 ) ? "positive":
                    ( a < 0)? "negetive" :"zero" ;
        System.out.println("the number a is positive:"+number);*/

        int year =2020;
        String leap =((year % 400 == 0 )? "leap year" :
                     (year % 4 == 0)? "leap year":
                      (year != 100)? "leap not ayear":
                      "not a leap year");
        System.out.println("leap yaer:"+leap);

    }
}
//Check Whether a Year Is a Leap Year
public class leepyear {

    public static void main(String[] args) {
        int year = 2024;
        if (year % 400 == 0 ||(year % 4 == 0 && year % 100 != 0)) {
            System.out.println("the year 2024 is leep year");
        } else {
        System.out.println("the 2024 is not leep year");
        }
    }

}

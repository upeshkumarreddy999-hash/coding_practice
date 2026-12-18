 import java.util.Scanner;
public class characters {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three characters: ");

        char a = sc.next().charAt(0);
        char b = sc.next().charAt(0);
        char c = sc.next().charAt(0);

        if ((a >= 'A' && a <= 'Z') &&
            (b >= 'A' && b <= 'Z') &&
            (c >= 'A' && c <= 'Z')) {

            System.out.println("Uppercase Alphabets");

        } else if ((a >= 'a' && a <= 'z') &&
                   (b >= 'a' && b <= 'z') &&
                   (c >= 'a' && c <= 'z')) {

            System.out.println("Lowercase Alphabets");

        } else if ((a >= '0' && a <= '9') &&
                   (b >= '0' && b <= '9') &&
                   (c >= '0' && c <= '9')) {

            System.out.println("Digits");

        } else if (!(a >= 'A' && a <= 'Z') &&
                   !(a >= 'a' && a <= 'z') &&
                   !(a >= '0' && a <= '9') &&
                   !(b >= 'A' && b <= 'Z') &&
                   !(b >= 'a' && b <= 'z') &&
                   !(b >= '0' && b <= '9') &&
                   !(c >= 'A' && c <= 'Z') &&
                   !(c >= 'a' && c <= 'z') &&
                   !(c >= '0' && c <= '9')) {

            System.out.println("Special Characters");

        } else {

            System.out.println("Mixed Characters");
        }

        if (b == a + 1 && c == b + 1) {
            System.out.println("Sequential Characters");
        } else {
            System.out.println("Not Sequential Characters");
        }

        sc.close();
    }
}
    


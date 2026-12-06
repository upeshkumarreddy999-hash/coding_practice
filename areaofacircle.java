
import java.util.Scanner;

public class areaofacircle {

    public static void main(String[] args) {
        //Take the radius of a circle and calculate its area.
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the radius:");
        double radius = sc.nextDouble();

        /*formula :pi(r)2
            or
            math.PI*/
        double area = Math.PI * radius * radius;// double area =3.14*radius*radius;
        System.out.println("area:" + area);

    }

}

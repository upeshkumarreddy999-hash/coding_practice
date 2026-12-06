
/** 87. Select food category and food item using nested switch
 * Logic:
 * 1. Declare a food category choice.
 * 2. Outer switch selects Vegetarian or Non-Vegetarian.
 * 3. Inner switch selects a food item.
 * 4. Display the selected food item.
 * 5. Handle invalid choices. */
import java.util.Scanner;

class conditional22 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1.Food");
        System.out.println("2.drink");
        System.out.println("please enter what u want:");
        int category = sc.nextInt();
        switch (category) {
            case 1:
                System.out.println("1.apple");
                System.out.println("2.bananna");
                System.out.println("enter your food:");
                int food = sc.nextInt();
                switch (food) {
                    case 1:
                        System.out.println("congrajulations the apple was selected !");
                        break;
                    case 2:
                        System.out.println("congrajulations the bannana was selected !");
                        break;
                    default:
                        System.out.println("please enter right choice");
                        break;
                };
                break;
            case 2:
                System.out.println("1.orange");
                System.out.println("2.grape");
                System.out.println("please enter your drink");
                int drink = sc.nextInt();
                switch (drink) {
                    case 1:
                        System.out.println("congurajulatios the orange drink was selected !");
                        break;
                    case 2:
                        System.out.println("congurajulations the grape drink was selectd");
                        break;
                    default:
                        System.out.println("please enter right choice");
                        break;

                };
                default:
                    System.out.println("please enter right choice");
        };

    }
}

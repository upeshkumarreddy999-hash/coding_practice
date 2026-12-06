//Check weekday or weekend using multiple case labels 

public class conditional20 {

    public static void main(String[] args) {
        int day = 1;

        String dayname = switch (day) {

            case 1, 2, 3, 4, 5 ->
                "weekday";

            case 6, 7 ->
                "weekend";
            default ->
                "enter currect day number_______!";
        };

        System.out.println("DayName:" + dayname);
    }

}

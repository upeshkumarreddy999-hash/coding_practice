
public class variables12 {

    // Static Variable
    static int count = 0;

    // Constructor
    variables12() {
        count++;
    }

    public static void main(String[] args) {

        variables12 s1 = new variables12();
        variables12 s2 = new variables12();
        variables12 s3 = new variables12();

        System.out.println("Total number of objects created: " + count);
    }
}

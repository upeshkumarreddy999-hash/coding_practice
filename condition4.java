// Check Whether a Bank Account Has Sufficient Balance for a Withdrawal

public class condition4 {

    public static void main(String[] args) {
        double balance = 5000;
        double amount = 2000;
        if (balance >= amount) {
            System.out.println("withdreal succesfully");
            System.out.println("remaining balance :" + (balance - amount));

        } else {
            System.out.println("there are no sufficient balance");
        }
    }

}

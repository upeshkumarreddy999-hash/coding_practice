import java.util.Scanner;
/*Create a bank balance variable and add a deposit using +=.
Subtract a withdrawal amount from a bank balance using -=.
Calculate the final value after performing multiple compound assignments.*/

public class operator4 {
    public static void main(String[] args) {
        /**int bankbalance =10000;
        int deposit =2000;

        bankbalance+=deposit;//bankbalanec=bankbalance+deposit;
        System.out.println("the total bank balance:"+bankbalance);*/

        /**int bankbalance =10000;
        int withdrawal=1000;
        bankbalance-=withdrawal;//bankbalance=banklance-withdrwal
        System.out.println("substraction:"+bankbalance);*/

        Scanner sc =new Scanner(System.in);
        System.out.println("enter a value:");
        int a=sc.nextInt();
        System.out.println("enter b value:" );
        int b =sc.nextInt();
        a+=b;
        a-=b;
        a*=b;
        a/=b;
        a%=b;
        System.out.println("final total value:"+a);









        

        
    }
    
}

//Write a Java program to find the greatest of three numbers using nested if.
public class conditional14{
    public static void main(String[] args) {
        int a= 10;
        int b=20;
        int c=30;
        if (a>b && a>c) {
            System.out.println("a is greater numbwer");
            
        }else{
            if(b>c){
                System.out.println("b is greater number");
            }
            else{
                System.out.println("c is greater number");
            }
        }
    }
}

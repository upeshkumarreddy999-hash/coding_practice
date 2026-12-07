//. Find the factorial of a number
public class looping16 {
    public static void main(String[] args) {
        int i =1;
        int number =5;
       int  factor =1;
        do { 
            factor =i*factor;
            i++;
        }
        while (i<=5);
      System.out.println(factor);
            
    }
    
}

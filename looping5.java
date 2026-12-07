

//Write a Java program to calculate the sum of even numbers between 1 to 100
public class looping5 {
    public static void main(String[] args) {
        int sum =0;
         for(int i =1 ; i<=100 ; i++){
            if(i%2 !=0){
                sum = sum+i;
            }
         }
          System.out.println("sum :"+sum);
    }
    
}

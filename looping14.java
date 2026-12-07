//Count numbers divisible by 3 between 1 and N
public class looping14 {
public static void main(String[] args) {
    int i =1;
    int count=0;
    while(i<=20){
        if(i % 3 == 0){
           count++;
        }
     i++;   
    }
    System.out.println("count  :"+count);

}    
}

// Find the average of array elements.
public class array10 {
    public static void main(String[] args) {
        int [] arr={10,20,30,40,50};
        int sum=0;
        for(int number:arr) sum=+number; 
        

        double average=(double) sum/arr.length;
        System.out.println("average:"+average);

    }
    
}

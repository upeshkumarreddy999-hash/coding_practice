//What is Array Traversal? 
public class array9 {
    public static void main(String[] args) {
        /*for loop
        int arr[]={10,20,30,40,50};
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }  */

        /*//while loop
         int arr[]={10,20,30,40,50};
          int i=0;
        while ( i<arr.length) { 
            System.out.println(arr[i]);
            i++;
            
        }*/

       /*  //do-while loop
          int arr[]={10,20,30,40,50};
          int i=0;

        do { 
              System.out.println(arr[i]);
            i++;
        } while (i<arr.length);*/

        //for-each loop
        int arr[]={10,20,30,40,50};

        for(int result : arr){
            System.out.println("result:"+result);
        }
        
    }
    
}

class looping1{
    public static void main(String[] args) 
    {
       /**  ////Print numbers from 1 to 10.
        for(int i = 1; i<10 ; i++){
            System.out.println("1 to 10:"+i);
        }
         System.out.println("\n");
        //Print numbers from 10 to 1.
        for (int a=10;a>0;a--) {
            System.out.println(a);
        }
        System.out.println("/n");
        //Print all even numbers from 1 to 50.*/

        for(int b = 1;b <= 50 ; b ++)
            {
           if(b % 2 == 0){
            System.out.println(b);
           }
        }
        System.out.println("\n");

        //Print numbers from 1 to 100 with a difference of 5.
     for(int c = 1; c <= 100; c += 5)
{
    System.out.println(c);
}
    }
}
//Java Program to Check Whether a Triangle Is Valid Using Its Three Sides
class triangle{
    public static void main(String[] args) {
        int a=10;
        int b=15;
        int c=-20;
        if(a>0&&b>0&&c>0){
        if (a+b>c && a+c>b && b+c>a) {
           System.out.println("the triangel is vaild useing three sides "); 
        }}
        else{
            System.out.println("the triangel is not vaild useing three sides ");
        }
    }
}
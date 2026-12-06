/*11. Static Variable
Create an Employee class with a static variable companyName. Create three objects and print the company name.*/
public class variables10 {
    static String companyname ="tcs";
    public static void main(String[] args) {
      variables10 p1=new variables10();
      variables10 p2=new variables10();
      variables10 p3=new variables10();
        System.out.println(p1.companyname);
        System.out.println(p2.companyname);
        System.out.println(p3.companyname);
        
    }
    
}

//12. Write a Java program to check whether a character is an uppercase letter. 
public class conditional23 {
    public static void main(String[] args) {
        char letter='q';
      
        if( letter>='A'|| letter<='B')
        {
            System.out.println("the given is character upper case");
        }
          int year =202;
      if(year%400==0 || (year%4==0 && year%100!=0)){
          System.out.println("the year is leap year");
      }
      else{
        System.out.println("it not leap year");
      }

    }
    
}

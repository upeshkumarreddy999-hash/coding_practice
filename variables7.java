/*9. Multiple Local Variables
Create two methods. Declare a local variable with the same name in both methods and print their values.*/

class variables7 {

    void display1() {
        int age = 10;
        String name = "upesh";
        System.out.println("age:"+age);
        System.out.println("name:"+name);

    }

    void display2() {
        int age = 30;
        String name = "navya";
        System.out.println("age:"+age);
        System.out.println("name:"+name);

    }

    public static void main(String[] args) {
        variables7 v = new variables7();
        v.display1();
        v.display2();

    }

}

//Change an existing array element 

public class array6 {

    public static void main(String[] args) {
        char ch[];

        ch = new char[4];

        ch[0] = 'A';
        ch[1] = 'B';
        ch[2] = 'c';
        ch[3] = 'D';

        ch[2] = 'S';
        for (int i = 0; i < ch.length; i++) {
            System.out.println(ch[i]);
        }

    }
}

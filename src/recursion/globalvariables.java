package recursion;

public class globalvariables {
    static int x=10;
    static void main() {
        x=9;
        System.out.println(x);
        int x=24;
        System.out.println(x);
        //fun();
       // System.out.println(x);

    }

    static void fun() {
        x=20;

    }
}

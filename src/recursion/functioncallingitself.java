package recursion;

public class functioncallingitself {
    static void main() {
        ajay(1);
    }
    public static void ajay(int n){
        if(n==11)return;
        System.out.println(n);
        ajay(n+1);
    }
}

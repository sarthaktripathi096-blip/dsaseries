package string;



public class stringbuilder {
    static void main() {
        StringBuilder s=new StringBuilder("sarthak");
        System.out.println(s.length()+" "+s.capacity());
        s.append("tripathi");
        s.setCharAt(1,'p');
        System.out.println(s);
    }
}

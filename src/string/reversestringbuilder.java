package string;

public class reversestringbuilder {
    static void main() {
        String s="sarthak";
        StringBuilder sb=new StringBuilder(s);
        sb.deleteCharAt(1);//bahut costly process hai
        sb.delete(3,6);
        //sb.reverse();
//        int i=0;int j=sb.length()-1;   //alternate method
//        while(i<=j){
//            char temp1=sb.charAt(i);
//            char temp2=sb.charAt(j);
//            sb.setCharAt(i,temp2);
//            sb.setCharAt(j,temp1);
//            i++;
//            j--;
//        }
        System.out.println(sb);
    }
}

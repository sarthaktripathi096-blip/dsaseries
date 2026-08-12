package string;

public class sumofallsubstringsofano {
    static void main() {
        String s="6759";
       int sum=0;
       for(int i=0;i<4;i++){
           for(int j=i+1;j<5;j++){
               String sub=s.substring(i,j);
               sum+=Integer.parseInt(sub);

           }

       }
        System.out.println(sum);
    }
}

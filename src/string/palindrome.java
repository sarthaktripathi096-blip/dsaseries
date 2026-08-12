package string;

public class palindrome {
    static void main() {
        String str="sars";
        int i=0;int j=str.length()-1;
        while(i<=j) {
            if (str.charAt(i) != str.charAt(j)) {
                System.out.println("not a palindrome");
                break;
            }

            i++;
            j--;
        }
            System.out.println("palindrome");





    }
}

package string;

public class numberofvowel {
    static void main(String[] args) {
        int count=0;
        String s="aeiou";
        for(int i=0;i<s.length();i++) {
            char ch = s.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;

            }
        }
            System.out.println(count);
    }
}

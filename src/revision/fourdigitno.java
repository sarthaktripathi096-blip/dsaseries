package revision;

import java.util.Scanner;

public class fourdigitno {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=0;
        while(n>0) {
            n = n / 10;
            count++;

        }
        if(count==4){
            System.out.println("4 digit no");
        }
        else System.out.println("not a 4 digit no");
    }
}

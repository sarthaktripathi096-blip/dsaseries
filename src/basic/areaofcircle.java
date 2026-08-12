package basic;

import java.util.Scanner;

public class areaofcircle {
    static void main() {
        Scanner sc = new Scanner(System.in);
        double r = sc.nextInt();
        double area = 4/3*3.14*r*r*r;
        System.out.println(area);

    }
}

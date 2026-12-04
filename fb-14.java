14.surface area and volume of a sphere.

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double r = sc.nextDouble();
        System.out.println(4 * 3.14 * r * r);
        System.out.println((4.0 / 3) * 3.14 * r * r * r);
        sc.close();
    }
}


output:
78.356

77114.16396415999
2014119.143858573
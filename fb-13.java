13.surface area and volume of a cuboid.

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt();
        int b = sc.nextInt();
        int h = sc.nextInt();
        System.out.println(2 * (l*b + b*h + h*l));
        System.out.println(l * b * h);
        sc.close();
    }
}

output:
7
4
8

232
224

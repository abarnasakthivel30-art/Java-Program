15.surface area and volume of a cylinder


import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double r = sc.nextDouble();
        double h = sc.nextDouble();
        System.out.println(2 * 3.14 * r * (r + h));
        System.out.println(3.14 * r * r * h);
        sc.close();
    }
}


output:

45.365
78.256

35218.6586562
505695.540702584

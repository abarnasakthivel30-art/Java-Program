16.checke 2 num are equal

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(a==b);
        sc.close();
    }
}

outout:1
5
9
false
output:2
5
5
true
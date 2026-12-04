17.power of 2

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println(a > 0 && (a & (a - 1)) == 0);
        sc.close();
    }
}

output:1
8
true
output:2
82
false
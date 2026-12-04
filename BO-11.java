11.to print the middle element

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println((a/10)%10);
        sc.close();
    }
}

output:

535
3 
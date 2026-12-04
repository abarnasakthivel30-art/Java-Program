19.find the greatest of three number

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        System.out.println((a>b&&a>c)?a:(b>c)?b:c);
        sc.close();
    }
}

output:
59
8
32

59

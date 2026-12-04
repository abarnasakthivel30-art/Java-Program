12.to print the absolute value of a number

import java.util.Scanner;
class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int absolute = Math.abs(num);
        System.out.println("Absolute value = " + absolute);
        sc.close();
    }
}

output:
Enter a number: -54
Absolute value = 54

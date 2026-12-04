10.sum of 1st and last digit of 3 digit number


import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int first = n / 100;
        int last = n % 10;
        int sum = first + last;
        System.out.println(sum);
        sc.close();
    }
}

output:
535
10
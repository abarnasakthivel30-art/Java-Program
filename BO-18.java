18.positive or negative


import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println(a > 0 ? "positive" : a < 0 ? "negative" : "Zero");
        sc.close();
    }
}

output:1
56
positive
output:2
59
negative
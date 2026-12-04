20.pass/fail result based on marks

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println(a >= 35 ? "pass" : "fail");
        sc.close();
    }
} 

output:1
35
pass
output:2
89
pass
output:3
34
fail
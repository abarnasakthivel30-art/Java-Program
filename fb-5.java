5.distance b/t 2 points
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();
        System.out.println(Math.sqrt(Math.pow(x2-x1, 2) + Math.pow(y2-y1, 2)));
        sc.close();
    }
}

output:

8
6
7
3
3.1622776601683795


import java.util.Scanner;
public class day98 {
    static int f(int a) {
        if (a <= 1) return a;
        return f(a - 1) + f(a - 2);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.print(f(i) + " ");
        }
    }
}

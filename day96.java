import java.util.Scanner;
public class day96 {
    static int a(int b) {
        return b * b;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("sisi : ");
        int s = input.nextInt();
        System.out.println("luasnya : " + a(s));
    }
}

import java.util.Scanner;
public class day94 {
    static void a(int b, int c) {
        System.out.println("hasil: " + (b + c));
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("angka pertama: ");
        int b = input.nextInt();

        System.out.print("angka kedua: ");
        int c = input.nextInt();

        a(b, c);
    }
} 

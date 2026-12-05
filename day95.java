import java.util.Scanner;
public class day95 {
    static int p(int a, int b, int pilih) {
        if (pilih == 1) {
            return a + b;
        } else if (pilih == 2) {
            return a - b;
        } else if (pilih == 3) {
            return a * b;
        } else {
            return a / b;
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        int b = input.nextInt();
        System.out.println("tambah: " + p(a, b, 1));
        System.out.println("kurang: " + p(a, b, 2));
        System.out.println("kali: " + p(a, b, 3));
        System.out.println("bagi: " + p(a, b, 4));
    }
}
 

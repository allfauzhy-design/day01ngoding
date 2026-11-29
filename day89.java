import java.util.Scanner;
public class day89 {
    static int tambah(int a, int b) {
        return a + b;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("kasi masuk angkamu : ");
        int a = input.nextInt();
        System.out.print("kasi masuk lagi : ");
        int b = input.nextInt();
        System.out.println("hasilnya : " + tambah(a, b));
    }
}

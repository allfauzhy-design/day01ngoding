import java.util.Scanner;
public class day92 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("angka : ");
        double a = input.nextDouble();

        System.out.println("ceil: " + Math.ceil(a));
        System.out.println("floor: " + Math.floor(a));
        System.out.println("round: " + Math.round(a));
    }
}

public class day97{
    static void s(int a) {
        if (a == 0) {
            return;
        }
        System.out.println(a);
        s(a - 1);
    }
    public static void main(String[] args) {
        s(5);
    }
}

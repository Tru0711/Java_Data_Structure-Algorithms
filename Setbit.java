public class Setbit {
    public static void main(String[] args) {
        int x = 11;

        x = x | (1<<6);
        System.out.println(x);
    }
}

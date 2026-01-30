public class GCD {
    public static void main(String[] args) {

        int a = 24;   // first number
        int b = 36;   // second number

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        System.out.println("GCD = " + a);
    }
}
 
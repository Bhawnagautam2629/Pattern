import java.util.Scanner;

public class FindValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int x = sc.nextInt();

        int count = 0;

        if (x == 0) {
            count = 1;
        } else {
            while (x != 0) {
                x = x / 10;
                count++;
            }
        }

        System.out.println("Number of digits = " + count);

        sc.close(); // close scanner
    }
}

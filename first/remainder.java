
// 5. Compute Quotient and Remainder
import java.util.Scanner;

public class remainder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter dividend: ");
        int a = sc.nextInt();
        System.out.print("Enter divisor: ");
        int b = sc.nextInt();
        System.out.println("Quotient  = " + (a / b));
        System.out.println("Remainder = " + (a % b));
    }
}
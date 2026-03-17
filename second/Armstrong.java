
// 17. Check Armstrong Number
import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt(), orig = n, sum = 0;
        int digits = String.valueOf(n).length();
        while (n != 0) {
            sum += Math.pow(n % 10, digits);
            n /= 10;
        }
        System.out.println(orig == sum ? "Armstrong" : "Not Armstrong");
    }
}
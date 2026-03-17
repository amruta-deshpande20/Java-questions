
// 13. Round a Number to n Decimal Places
import java.util.Scanner;

public class roundUp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        double num = sc.nextDouble();
        System.out.print("Enter decimal places (n): ");
        int n = sc.nextInt();
        double factor = Math.pow(10, n);
        double rounded = Math.round(num * factor) / factor;
        System.out.println("Rounded value = " + rounded);
    }
}
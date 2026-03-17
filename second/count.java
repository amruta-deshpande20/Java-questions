
// 11. Count Number of Digits in an Integer
import java.util.Scanner;

public class count {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        int count = String.valueOf(Math.abs(n)).length();
        System.out.println("Digits = " + count);
    }
}
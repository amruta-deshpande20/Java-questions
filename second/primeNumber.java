
// 15. Check Prime or Not
import java.util.Scanner;

public class primeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        boolean prime = n > 1;
        for (int i = 2; i <= n - 1; i++)
            if (n % i == 0) {
                prime = false;
                break;
            }
        System.out.println(n + (prime ? " is Prime" : " is Not Prime"));
    }
}
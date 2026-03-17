import java.util.Scanner;

public class prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start: ");
        int s = sc.nextInt();
        System.out.print("Enter end: ");
        int e = sc.nextInt();

        for (int n = s; n <= e; n++) {
            boolean prime = true;

            if (n < 2)
                prime = false;

            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    prime = false;
                    break;
                }
            }

            if (prime)
                System.out.print(n + " ");
        }
    }
}

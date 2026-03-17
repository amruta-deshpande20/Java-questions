import java.util.Scanner;

public class fibonacci {

    static int fib(int n) {
        if (n == 0)
            return 0;
        if (n == 1)
            return 1;
        return fib(n - 1) + fib(n - 2); // recursive case
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter terms: ");
        int n = sc.nextInt();

        System.out.print("Fibonacci: ");
        for (int i = 1; i <= n; i++)
            System.out.print(fib(i) + " ");
    }
}

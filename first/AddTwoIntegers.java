
// 2. Add Two Integers
import java.util.Scanner;

public class AddTwoIntegers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter first number: ");
        int a = sc.nextInt();
        System.out.print("enter second number: ");
        int b = sc.nextInt();
        System.out.println("Addition is :" + (a + b));
    }
}
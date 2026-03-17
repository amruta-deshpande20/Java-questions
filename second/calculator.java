
// 20. Simple Calculator using switch-case
import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter num1, operator (+,-,*,/), num2: ");
        double a = sc.nextDouble();
        char op = sc.next().charAt(0);
        double b = sc.nextDouble();
        switch (op) {
            case '+':
                System.out.println("= " + (a + b));
                break;
            case '-':
                System.out.println("= " + (a - b));
                break;
            case '*':
                System.out.println("= " + (a * b));
                break;
            case '/':
                System.out.println("= " + (a / b));
                break;
            default:
                System.out.println("Invalid operator");
        }
    }
}
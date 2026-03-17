
// 11. Find the Frequency of a Character in a String
import java.util.Scanner;

public class frequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        System.out.print("Enter character : ");
        char c = sc.next().charAt(0);
        int count = 0;
        for (char ch : str.toCharArray())
            if (ch == c)
                count++;
        System.out.println("Frequency of '" + c + "' = " + count);
    }
}
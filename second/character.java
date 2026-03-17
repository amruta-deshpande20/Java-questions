
// 3. Check Whether a Character is Alphabet or Not
import java.util.Scanner;

public class character {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char c = sc.next().charAt(0);
        if (Character.isLetter(c))
            System.out.println(c + " is an Alphabet");
        else
            System.out.println(c + " is not an Alphabet");
    }
}

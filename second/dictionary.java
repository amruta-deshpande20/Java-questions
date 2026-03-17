
// 22. Sort in Lexicographical (Dictionary) Order
//copied

import java.util.Scanner;
import java.util.Arrays;

public class dictionary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many words? ");
        int n = sc.nextInt();
        String[] words = new String[n];
        for (int i = 0; i < n; i++)
            words[i] = sc.next();
        Arrays.sort(words);
        System.out.println("Sorted: " + Arrays.toString(words));
    }
}
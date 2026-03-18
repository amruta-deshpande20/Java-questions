import java.util.Arrays;

public class greaterelement {
    public static int[] nextGreater(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];
        int[] stack = new int[n]; // stack
        int top = -1;

        for (int i = n - 1; i >= 0; i--) {

            while (top != -1 && stack[top] <= arr[i]) {
                top--; // pop
            }
            // No greater element found
            result[i] = (top == -1) ? -1 : stack[top];

            stack[++top] = arr[i]; // push current element
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = { 4, 5, 2, 10, 8 };
        System.out.println(Arrays.toString(nextGreater(arr)));
    }
}

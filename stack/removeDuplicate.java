public class removeDuplicate {
    public static String removeDuplicates(String s) {
        char[] stack = new char[s.length()]; // stack
        int top = -1;

        for (char c : s.toCharArray()) {
            if (top != -1 && stack[top] == c) { // (if same)
                top--; // pop
            } else {
                stack[++top] = c; // push
            }
        }

        // Build result
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i <= top; i++) {
            sb.append(stack[i]);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(removeDuplicates("abbaca"));
    }
}
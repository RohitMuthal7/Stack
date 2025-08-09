// Program Name: Duplicate Parentheses Checker using Stack

package STACK;
import java.util.Stack;

public class Stack9 {

    // Function to check for duplicate parentheses in an expression
    public static boolean isDuplicate(String str) {
        Stack<Character> s = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // If it's a closing bracket
            if (ch == ')') {
                int count = 0;

                // Pop until we find an opening bracket
                while ( s.pop() != '(') {
                    count++;
                }
                // If count < 1, it means there were no characters between '()' → duplicate
                if (count < 1) return true;
            } else {
                // Push everything else including '(', 'a', '+', etc.
                s.push(ch);
            }
        }
        // If no duplicates found
        return false;
    }

    public static void main(String[] args) {
        String str1 = "((a+b))";  // true → duplicate
        String str2 = "(a+b)";    // false → no duplicate
        System.out.println(isDuplicate(str1));  // Output: true
        System.out.println(isDuplicate(str2));  // Output: false
    }
}

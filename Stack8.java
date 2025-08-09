// Program Name: Valid Parentheses Checker using Stack

package STACK;
import java.util.Stack;

public class Stack8 {

    // Function to check if the given string of parentheses is valid
    public static boolean isValid(String str) {
        // Create a Stack to store opening brackets
        Stack<Character> s = new Stack<>();

        // Traverse the entire string
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // If current character is an opening bracket, push it to the stack
            if (ch == '(' || ch == '[' || ch == '{') {
                s.push(ch);
            } else { // If it's a closing bracket
                // If stack is empty, it means there's no matching opening bracket
                if (s.isEmpty()) {
                    return false;
                }
                // Check if top of the stack matches with the current closing bracket
                if ((s.peek() == '(' && ch == ')') ||
                    (s.peek() == '{' && ch == '}') ||
                    (s.peek() == '[' && ch == ']')) {
                    s.pop(); // If matched, pop the top element
                } else {
                    return false; // Mismatched bracket
                }
            }
        }

        // If stack is empty after processing all characters, the string is valid
        return s.isEmpty();
    }

    public static void main(String[] args) {
        String str = "([{]})()"; // Test input string
        System.out.println(isValid(str)); // Output: true or false
        System.out.println(str);          // Print the original string
    }
}

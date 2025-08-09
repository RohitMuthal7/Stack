// Program Name: Reverse a String using Stack

package MAINFOLDER;

import java.util.Stack;

public class Stack4 {

    // Function to reverse a string using a stack
    public static String ReverseStr(String str) {
        // Step 1: Create a stack to store characters
        Stack<Character> s = new Stack<>();

        // Step 2: Push each character of the string into the stack
        int idx = 0;
        while (idx < str.length()) {
            s.push(str.charAt(idx));
            idx++;
            System.out.println("this is Index : " + idx);
            System.out.println("This is Lenght : " + str.length());
        }

        // Step 3: Pop characters from the stack and append to result
        StringBuilder result = new StringBuilder("");
        while (!s.isEmpty()) {
            char curr = s.pop();        // get top character
            result.append(curr);        // build reversed string
        }

        // Step 4: Return the reversed string
        return result.toString();
    }

    public static void main(String[] args) {
        String str = "abc";  // original string

        String result = ReverseStr(str);  // reverse it using stack

        System.out.println(">" + result + "<");  // output: >cba<
    }
}

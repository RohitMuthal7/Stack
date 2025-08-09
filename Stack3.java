// Program Name: Push Element at Bottom of Stack using Recursion

package STACK;

import java.util.Stack;

public class Stack3 {

    // Function to push an element at the bottom of the stack
    public static void pushAtBottom(Stack<Integer> s, int data) {
        // If stack is empty, insert the element
        if (s.isEmpty()) {
            s.push(data);
            return;
        }

        // Step 1: Remove top element
        int top = s.pop();
        

        // Step 2: Recursively call to reach bottom
        pushAtBottom(s, data);

        // Step 3: Push the stored element back on top
        s.push(top);
    }

    public static void main(String[] args) {
        // Create a stack
        Stack<Integer> s = new Stack<>();

        // Push elements into the stack
        s.push(1);
        s.push(2);
        s.push(3);

        // Push 4 at the bottom of the stack
        pushAtBottom(s, 7777);

        // Print the final stack (from top to bottom)
        while (!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();
        }
    }
}

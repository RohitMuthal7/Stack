package STACK;

import java.util.Stack;

public class Stack5 {

    // Function to insert an element at the bottom of the stack
    public static void PushAtBottom(Stack<Integer> s, int data) {
        // Base case: if stack is empty, push the data
        if (s.isEmpty()) {
            s.push(data);
            return;
        }

        // Store and remove the top element
        int top = s.pop();

        // Recursive call to reach the bottom of the stack
        PushAtBottom(s, data);

        // After the bottom is reached and data is inserted, push the stored elements back
        s.push(top);
    }

    // Function to reverse the stack using recursion    
    public static void ReverseStack(Stack<Integer> s) {
        // Base case: if stack is empty, return
        if (s.isEmpty()) {
            return;
        }

        // Remove the top element
        int top = s.pop();

        // Recursive call to reverse the remaining stack
        ReverseStack(s);

        // Push the removed element at the bottom
        PushAtBottom(s, top);
    }

    // Function to print and empty the stack
    public static void Print(Stack<Integer> s) {
        while (!s.isEmpty()) {
            System.out.println(s.pop());
        }
    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();

        // Pushing elements to the stack
        s.push(1);
        s.push(2);
        s.push(3);

        // Reversing the stack
        ReverseStack(s);

        System.out.println("After Reverse");

        // Printing the reversed stack
        Print(s);
    }
}

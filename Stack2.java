// 📚 STACK USING LINKED LIST IN JAVA
// This program demonstrates a custom Stack implementation using a singly linked list.
// Key operations: push, pop, peek, isEmpty

package STACK;
import java.util.ArrayList;

public class Stack2 {

    // 🔹 Node class representing a single element in the linked list (stack)
    static class Node {
        int data;
        Node next;

        // Constructor to initialize the node
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // 🔹 StackB class with basic stack operations (LIFO)
    public static class StackB {
        static Node head = null; // Head of the linked list represents the top of the stack

        // ✅ Check if stack is empty
        public static boolean isEmpty() {
            return head == null;
        }

        // ✅ Push operation - insert at the beginning (top of stack)
        public static void push(int data) {
            Node newNode = new Node(data); // create new node
            if (isEmpty()) {
                head = newNode; // stack was empty, now new node is top
                return;
            }
            newNode.next = head; // point new node to current top
            head = newNode; // update head to new node
        }

        // ✅ Pop operation - remove and return the top element
        public static int pop() {
            if (isEmpty()) {
                return -1; // underflow condition
            }
            int top = head.data; // store top data
            head = head.next; // move head to next node
            return top; // return popped data
        }

        // ✅ Peek operation - return top element without removing it
        public static int peek() {
            if (isEmpty()) {
                return -1; // underflow
            }
            return head.data;
        }
    }

    // 🔹 Main method to test the custom stack
    public static void main(String[] args) {
        StackB s = new StackB(); // Create stack object

        // Push elements onto stack
        s.push(3);
        s.push(2);
        s.push(1);

        // Pop and print all elements from top to bottom
        while (!s.isEmpty()) {
            System.out.println(s.peek()); // Show top element
            s.pop(); // Remove top element
        }
    }
}

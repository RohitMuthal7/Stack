// Program Name: Next Greater Element using Stack (Right to Left Approach)

package STACK;
import java.util.Stack;

public class Stack7 {
    public static void main(String[] args) {
        // Input array
        int arr[] = {1, 3, 4, 2};
        
        // Stack to store indices of array elements
        Stack<Integer> s = new Stack<>();
        
        // Array to store results
        int NextGreter[] = new int[arr.length];

        // Traverse from right to left
        for (int i = arr.length - 1; i >= 0; i--) {
            
            // Pop elements from stack while current element is greater or equal
            while (!s.isEmpty() && s.peek() <= arr[i]) {
                s.pop();
            }

            // If stack is empty, no greater element on right
            if (s.isEmpty()) {
                NextGreter[i] = -1;
            } else {
                // Stack top is the next greater element
                NextGreter[i] = s.peek();
            }

            // Push current index to stack
            s.push(arr[i]);
        }

        // Print the result array
        for (int i = 0; i < NextGreter.length; i++) {
            System.out.print(NextGreter[i] + " ");
        }
        System.out.println();
     
    }
}
/*
This type of stack problem has 4 common variations:
1. Traverse from right to left → (Next Greater Element to the right) ✅ [Used in this program]
2. Traverse from left to right → (Next Greater Element to the left)
3. Use stack to find next **greater** element → (arr[s.peek()] <= arr[i])
4. Use stack to find next **smaller** element → (arr[s.peek()] >= arr[i])
*/

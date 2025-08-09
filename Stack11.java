package STACK;
import java.util.Stack;

public class Stack11 {

    // Function to calculate the Maximum Area in Histogram
    public static int MaxArea(int arr[]) {
        int MaxArea = 0; // Stores the final maximum area
        int n = arr.length;

        // Arrays to store index of next smaller elements on left and right
        int NextSmallLeft[] = new int[n];
        int NextSmallRight[] = new int[n];

        Stack<Integer> s = new Stack<>();

        // Step 1: Find Next Smaller to Left (NSL) for each bar
        for (int i = 0; i < n; i++) {
            // Pop until we find a smaller element
            while (!s.isEmpty() && arr[s.peek()] >= arr[i]) {
                s.pop();
            }
            // If stack is empty, no smaller element on left
            if (s.isEmpty()) {
                NextSmallLeft[i] = -1;
            } else {
                NextSmallLeft[i] = s.peek();
            }
            // Push current index
            s.push(i);
        }

        // Step 2: Find Next Smaller to Right (NSR) for each bar
        s.clear(); // Clear stack to reuse
        for (int i = n - 1; i >= 0; i--) {
            // Pop until we find a smaller element
            while (!s.isEmpty() && arr[s.peek()] >= arr[i]) {
                s.pop();
            }
            // If stack is empty, no smaller element on right
            if (s.isEmpty()) {
                NextSmallRight[i] = n;
            } else {
                NextSmallRight[i] = s.peek();
            }
            // Push current index
            s.push(i);
        }

        // Step 3: Calculate area for each bar and update max area
        for (int i = 0; i < n; i++) {
            int height = arr[i]; // Height of current bar
            int width = NextSmallRight[i] - NextSmallLeft[i] - 1; // Width of rectangle
            int currArea = height * width; // Area with current bar as smallest

            // Update maximum area if current is greater
            MaxArea = Math.max(MaxArea, currArea);
        }

        return MaxArea; // Return the final answer
    }

    public static void main(String[] args) {
        int arr[] = {6, 2, 5, 4, 5, 1, 6}; // Sample histogram input
        // Print the result returned by MaxArea()
        System.out.println("The Max Area is: " + MaxArea(arr));
    }
}

package STACK;
import java.util.Stack;
// This code without int , return function 

public class Stack10 {
    public static void MaxArea(int arr[]) {
        int MaxArea = 0;
        int n = arr.length;
        int NextSmallLeft[] = new int[n];
        int NextSmallRight[] = new int[n];

        Stack<Integer> s = new Stack<>();

        // Next Smaller to Left
        for (int i = 0; i < n; i++) {
            while (!s.isEmpty() && arr[s.peek()] >= arr[i]) {
                s.pop();
            }
            if (s.isEmpty()) {
                NextSmallLeft[i] = -1;
            } else {
                NextSmallLeft[i] = s.peek();
            }
            s.push(i);
        }

        // Clear stack before reuse
        s.clear();

        // Next Smaller to Right
        for (int i = n - 1; i >= 0; i--) {
            while (!s.isEmpty() && arr[s.peek()] >= arr[i]) {
                s.pop();
            }
            if (s.isEmpty()) {
                NextSmallRight[i] = n;
            } else {
                NextSmallRight[i] = s.peek();
            }
            s.push(i);
        }

        // Calculate Max Area
        for (int i = 0; i < n; i++) {
            int height = arr[i];
            int width = NextSmallRight[i] - NextSmallLeft[i] - 1;
            int currArea = height * width;
            MaxArea = Math.max(MaxArea, currArea);
        }

        System.out.println("The Max Area is : " + MaxArea);
    }

    public static void main(String[] args) {
        int arr[] = {6, 2, 5, 4, 5, 1, 6};
        MaxArea(arr);
    }
}

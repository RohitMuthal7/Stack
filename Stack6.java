// Program: Stock Span Problem using Stack in Java
// This program calculates the stock span for each day.
// The span of the stock’s price today is defined as the number of consecutive days 
// leading up to today where the price of the stock was less than or equal to today’s price.

package STACK;
import java.util.Stack;

public class Stack6 {

    // Function to calculate stock span
    public static void StockSpan(int Stock[], int span[]) {
        Stack<Integer> s = new Stack<>();

        // First day span is always 1
        span[0] = 1;
        s.push(0); // push index of first element

        // Iterate through the rest of the stock prices
        for (int i = 1; i < Stock.length; i++) {
            int currprice = Stock[i];

            // Pop elements from the stack while current price is greater
            // than price at the index stored at the top of the stack
            while (!s.isEmpty() && currprice > Stock[s.peek()]) {
                s.pop();
            }

            // If stack is empty, all previous prices were smaller
            if (s.isEmpty()) {
                span[i] = i + 1;
            } else {
                // Calculate span as difference between current index and index of last higher price
                span[i] = i - s.peek();
            }

            // Push current index to stack
            s.push(i);
        }
    }

    public static void main(String[] args) {
        int Stock[] = {100, 80, 60, 70, 75, 86, 90, 50};
        int span[] = new int[Stock.length];

        // Call function to calculate span
        StockSpan(Stock, span);

        // Print the calculated span array
        System.out.print("Stock Span Array: ");
        for (int i = 0; i < span.length; i++) {
            System.out.print(span[i] + " ");
        }
    }
}

package STACK;
import java.util.*;
import java.util.Stack;

public class StackB {

    public int[] NextGreterEle(int[] num1, int[] num2) {
        Stack<Integer> s = new Stack<>();
        int[] nextGreater = new int[num2.length];

        for (int i = num2.length - 1; i >= 0; i--) {
            while (!s.isEmpty() && s.peek() <= num2[i]) {
                s.pop();
            }

            if (s.isEmpty()) {
                nextGreater[i] = -1;
            } else {
                nextGreater[i] = s.peek();
            }

            s.push(num2[i]);
        }

        int[] result = new int[num1.length];

        for (int i = 0; i < num1.length; i++) {
            for (int j = 0; j < num2.length; j++) {
                if (num1[i] == num2[j]) {
                    result[i] = nextGreater[j];
                    break;
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        StackB obj = new StackB();

        int[] num1 = {4, 1, 2};
        int[] num2 = {1, 3, 4, 2};

        int[] ans = obj.NextGreterEle(num1, num2);

        System.out.println("Next Greater Elements: " + Arrays.toString(ans));
    }
}

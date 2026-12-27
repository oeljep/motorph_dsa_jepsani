package src.excercises;

import java.util.Scanner;
import java.util.Stack;

public class Stacks {

    public static void main(String[] args) {
        // Exercise 1: Checking Balanced Parentheses Using a Stack
        Stack<String> stack = new Stack<>();
        stack.push("((()))");
        stack.push("(())");
        stack.push("(()");
        stack.push("())");

        for (int i = 0; i < stack.size(); i++) {
            String parentheses = stack.get(i);
            boolean result = isBalanced(parentheses);

            System.out.println("parentheses" + (i + 1) + ": " + result);
        }

        // Exercise 2: Demonstrating Stack Operations and LIFO
        Stack<String> MemberStack = new Stack<>();
        MemberStack.push("Alice");
        MemberStack.push("Bob");
        MemberStack.push("Charlie");

        System.out.println("Top element: " + MemberStack.peek());
        System.out.println("Popped element: " + MemberStack.pop());
        System.out.println("Popped element: " + MemberStack.pop());
        System.out.println("Popped element: " + MemberStack.pop());
        System.out.println("Is the stack empty?: " + MemberStack.isEmpty());

    }

    // Helper methods
    private static boolean isBalanced(String parentheses) {
        if (parentheses == null || parentheses.length() % 2 != 0) {
            return false;
        }
        Stack<Character> stack = new Stack<>();
        for (char c : parentheses.toCharArray()) {
            if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                if (stack.isEmpty()) {
                    return false;
                }
                stack.pop();
            }
        }
        return stack.isEmpty();
    }
}

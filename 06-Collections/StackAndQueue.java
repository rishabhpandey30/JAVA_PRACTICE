import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

/**
 * StackAndQueue.java
 * Demonstrates Stack (LIFO) for balanced parentheses checking and Queue (FIFO) for task scheduling.
 */
public class StackAndQueue {
    public static boolean isBalancedParentheses(String expr) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char ch : expr.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if ((ch == ')' && top != '(')
                        || (ch == '}' && top != '{')
                        || (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        // 1. Stack example: Balanced parentheses
        String[] expressions = {"{[()]}", "{[(])}", "((a+b)*c)"};
        for (String expr : expressions) {
            System.out.println("Expression '" + expr + "' balanced? " + isBalancedParentheses(expr));
        }

        // 2. Queue example: Interview candidate queue (FIFO)
        Queue<String> interviewQueue = new LinkedList<>();
        interviewQueue.offer("Candidate-1 (Asha)");
        interviewQueue.offer("Candidate-2 (Ritik)");
        interviewQueue.offer("Candidate-3 (Zoya)");

        System.out.println("\nProcessing Interview Queue:");
        while (!interviewQueue.isEmpty()) {
            System.out.println("  Next up: " + interviewQueue.poll());
        }
    }
}

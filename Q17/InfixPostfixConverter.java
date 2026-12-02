import java.util.ArrayDeque;
import java.util.Scanner;

public class InfixPostfixConverter {

    static int precedence(char op) {
        if (op == '*' || op == '/') return 2;
        if (op == '+' || op == '-') return 1;
        return 0;
    }

    static boolean isOperator(char ch) {
        return ch == '+' || ch == '-' || ch == '*' || ch == '/';
    }

    static String toRPN(String infix) {
        // the tutorial's sample uses a long dash (–), so treat it as minus
        infix = infix.replace('\u2013', '-').replace('\u2014', '-');

        ArrayDeque<Character> stack = new ArrayDeque<>();
        StringBuilder output = new StringBuilder();

        int i = 0;
        while (i < infix.length()) {
            char ch = infix.charAt(i);

            if (Character.isDigit(ch)) {                 // operand: read the whole number
                while (i < infix.length() && Character.isDigit(infix.charAt(i))) {
                    output.append(infix.charAt(i));
                    i++;
                }
                output.append(' ');
                continue;
            }

            if (ch == '(') {
                stack.push(ch);
            } else if (ch == ')') {
                while (!stack.isEmpty() && stack.peek() != '(')
                    output.append(stack.pop()).append(' ');
                if (!stack.isEmpty())
                    stack.pop();                         // discard '('
            } else if (isOperator(ch)) {
                while (!stack.isEmpty() && stack.peek() != '('
                        && precedence(stack.peek()) >= precedence(ch))
                    output.append(stack.pop()).append(' ');
                stack.push(ch);
            }
            i++;
        }

        while (!stack.isEmpty())
            output.append(stack.pop()).append(' ');

        return output.toString().trim();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter infix expression: ");
        String infix = sc.nextLine();
        System.out.println(toRPN(infix));
    }
}

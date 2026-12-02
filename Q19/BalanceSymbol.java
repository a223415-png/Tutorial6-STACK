import java.util.ArrayDeque;
import java.util.Scanner;

public class BalanceSymbol {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        if (!input.contains(";")) {
            System.out.println("ERROR: no END OF STRING in the expression");
            return;
        }

        ArrayDeque<Character> stack = new ArrayDeque<>();
        boolean balanced = true;

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            if (ch == ';')
                break;                                   // end of input

            if (ch == '(' || ch == '[') {
                stack.push(ch);                          // opening: push
            } else if (ch == ')' || ch == ']') {
                if (stack.isEmpty()) {                   // nothing to match
                    balanced = false;
                    break;
                }
                char open = stack.pop();
                boolean match = (open == '(' && ch == ')')
                             || (open == '[' && ch == ']');
                if (!match) {
                    balanced = false;
                    break;
                }
            }
            // any other character is ignored
        }

        if (balanced && !stack.isEmpty())                // unclosed opening symbols
            balanced = false;

        System.out.println(balanced ? "Balance" : "Unbalance");
    }
}

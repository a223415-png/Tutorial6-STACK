import java.util.ArrayDeque;
import java.util.Scanner;

public class PostfixMachine {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();

        // the expression must end with a semicolon
        if (!line.contains(";")) {
            System.out.println("ERROR: no END OF STRING in the expression");
            return;
        }

        String[] tokens = line.replace(";", " ; ").trim().split("\\s+");
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        try {
            for (String token : tokens) {
                if (token.equals(";"))
                    break;                               // stop reading

                if (token.equals("+") || token.equals("-")
                        || token.equals("*") || token.equals("/")) {
                    int operand2 = stack.pop();          // first popped = operand2
                    int operand1 = stack.pop();          // next popped  = operand1
                    int result = 0;

                    switch (token) {
                        case "+": result = operand1 + operand2; break;
                        case "-": result = operand1 - operand2; break;
                        case "*": result = operand1 * operand2; break;
                        case "/": result = operand1 / operand2; break;
                    }
                    stack.push(result);
                } else {
                    stack.push(Integer.parseInt(token)); // operand
                }
            }
            System.out.println(stack.pop());             // final answer
        } catch (ArithmeticException e) {
            System.out.println("ERROR: division by zero");
        } catch (Exception e) {
            System.out.println("ERROR: invalid expression");
        }
    }
}

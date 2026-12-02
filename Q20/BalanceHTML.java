import java.util.ArrayDeque;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BalanceHTML {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // read the HTML text (stop at an empty line)
        StringBuilder text = new StringBuilder();
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.trim().isEmpty())
                break;
            text.append(line).append(" ");
        }

        // finds <p> <b> <i> <u> and their closing tags
        Pattern tag = Pattern.compile("<\\s*(/?)\\s*([pbiu])\\s*>", Pattern.CASE_INSENSITIVE);
        Matcher m = tag.matcher(text);

        ArrayDeque<String> stack = new ArrayDeque<>();
        boolean balanced = true;

        while (m.find()) {
            boolean closing = m.group(1).equals("/");
            String name = m.group(2).toLowerCase();

            if (!closing) {
                stack.push(name);                        // opening tag: push
            } else {
                if (stack.isEmpty() || !stack.pop().equals(name)) {
                    balanced = false;                    // closing tag does not match
                    break;
                }
            }
        }

        if (!stack.isEmpty())                            // some tags were never closed
            balanced = false;

        System.out.println(balanced ? "Balance" : "Not balance");
    }
}

import java.util.ArrayDeque;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BalanceHTML {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

      
        StringBuilder text = new StringBuilder();
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.trim().isEmpty())
                break;
            text.append(line).append(" ");
        }

        
        Pattern tag = Pattern.compile("<\\s*(/?)\\s*([pbiu])\\s*>", Pattern.CASE_INSENSITIVE);
        Matcher m = tag.matcher(text);

        ArrayDeque<String> stack = new ArrayDeque<>();
        boolean balanced = true;

        while (m.find()) {
            boolean closing = m.group(1).equals("/");
            String name = m.group(2).toLowerCase();

            if (!closing) {
                stack.push(name);                       
            } else {
                if (stack.isEmpty() || !stack.pop().equals(name)) {
                    balanced = false;                   
                    break;
                }
            }
        }

        if (!stack.isEmpty())                            
            balanced = false;

        System.out.println(balanced ? "Balance" : "Not balance");
    }
}

import java.util.ArrayDeque;
import java.util.Deque;

public class PostfixToInfix {

    private static boolean isOperator(char symbol) {
        return symbol == '+' || symbol == '-' || symbol == '*' || symbol == '/' || symbol == '^';
    }

    public static String convert(String postfix) {
        Deque<String> operandStack = new ArrayDeque<>();

        for (int index = 0; index < postfix.length(); index++) {
            char symbol = postfix.charAt(index);
            if (Character.isWhitespace(symbol)) {
                continue;
            }
            if (isOperator(symbol)) {
                String rightOperand = operandStack.pop();
                String leftOperand = operandStack.pop();
                operandStack.push("(" + leftOperand + symbol + rightOperand + ")");
            } else {
                operandStack.push(String.valueOf(symbol));
            }
        }
        return operandStack.pop();
    }

    public static void main(String[] args) {
        String postfixExpression = "ABCD^E-FGH*+^*+I-";
        System.out.println("Postfix : " + postfixExpression);
        System.out.println("Infix   : " + convert(postfixExpression));
    }
}

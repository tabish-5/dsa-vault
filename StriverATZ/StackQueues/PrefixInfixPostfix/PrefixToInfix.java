import java.util.ArrayDeque;
import java.util.Deque;

public class PrefixToInfix {

    private static boolean isOperator(char symbol) {
        return symbol == '+' || symbol == '-' || symbol == '*' || symbol == '/' || symbol == '^';
    }

    public static String convert(String prefix) {
        Deque<String> operandStack = new ArrayDeque<>();

        for (int index = prefix.length() - 1; index >= 0; index--) {
            char symbol = prefix.charAt(index);
            if (Character.isWhitespace(symbol)) {
                continue;
            }
            if (isOperator(symbol)) {
                String leftOperand = operandStack.pop();
                String rightOperand = operandStack.pop();
                operandStack.push("(" + leftOperand + symbol + rightOperand + ")");
            } else {
                operandStack.push(String.valueOf(symbol));
            }
        }
        return operandStack.pop();
    }

    public static void main(String[] args) {
        String prefixExpression = "-+A*B^-^CDE+F*GHI";
        System.out.println("Prefix : " + prefixExpression);
        System.out.println("Infix  : " + convert(prefixExpression));
    }
}

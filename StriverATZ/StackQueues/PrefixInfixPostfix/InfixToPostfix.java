import java.util.ArrayDeque;
import java.util.Deque;

public class InfixToPostfix {

    private static int precedence(char operator) {
        switch (operator) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
            default:
                return 0;
        }
    }

    private static boolean shouldPopOperator(char stackTop, char current) {
        int topPrecedence = precedence(stackTop);
        int currentPrecedence = precedence(current);
        if (topPrecedence != currentPrecedence) {
            return topPrecedence > currentPrecedence;
        }
        return current != '^';
    }

    public static String convert(String infix) {
        StringBuilder postfix = new StringBuilder();
        Deque<Character> operatorStack = new ArrayDeque<>();

        for (int index = 0; index < infix.length(); index++) {
            char symbol = infix.charAt(index);
            if (Character.isWhitespace(symbol)) {
                continue;
            }
            if (Character.isLetterOrDigit(symbol)) {
                postfix.append(symbol);
            } else if (symbol == '(') {
                operatorStack.push(symbol);
            } else if (symbol == ')') {
                while (!operatorStack.isEmpty() && operatorStack.peek() != '(') {
                    postfix.append(operatorStack.pop());
                }
                if (!operatorStack.isEmpty()) {
                    operatorStack.pop();
                }
            } else {
                while (!operatorStack.isEmpty()
                        && operatorStack.peek() != '('
                        && shouldPopOperator(operatorStack.peek(), symbol)) {
                    postfix.append(operatorStack.pop());
                }
                operatorStack.push(symbol);
            }
        }

        while (!operatorStack.isEmpty()) {
            postfix.append(operatorStack.pop());
        }
        return postfix.toString();
    }

    public static void main(String[] args) {
        String infixExpression = "A+B*(C^D-E)^(F+G*H)-I";
        System.out.println("Infix   : " + infixExpression);
        System.out.println("Postfix : " + convert(infixExpression));
    }
}

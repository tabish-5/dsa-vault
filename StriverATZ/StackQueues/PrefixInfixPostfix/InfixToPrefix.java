import java.util.ArrayDeque;
import java.util.Deque;

public class InfixToPrefix {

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
        return current == '^';
    }

    private static String reverseWithSwappedBrackets(String infix) {
        StringBuilder reversed = new StringBuilder();
        for (int index = infix.length() - 1; index >= 0; index--) {
            char symbol = infix.charAt(index);
            if (symbol == '(') {
                reversed.append(')');
            } else if (symbol == ')') {
                reversed.append('(');
            } else {
                reversed.append(symbol);
            }
        }
        return reversed.toString();
    }

    public static String convert(String infix) {
        String reversedInfix = reverseWithSwappedBrackets(infix);
        StringBuilder reversedPrefix = new StringBuilder();
        Deque<Character> operatorStack = new ArrayDeque<>();

        for (int index = 0; index < reversedInfix.length(); index++) {
            char symbol = reversedInfix.charAt(index);
            if (Character.isWhitespace(symbol)) {
                continue;
            }
            if (Character.isLetterOrDigit(symbol)) {
                reversedPrefix.append(symbol);
            } else if (symbol == '(') {
                operatorStack.push(symbol);
            } else if (symbol == ')') {
                while (!operatorStack.isEmpty() && operatorStack.peek() != '(') {
                    reversedPrefix.append(operatorStack.pop());
                }
                if (!operatorStack.isEmpty()) {
                    operatorStack.pop();
                }
            } else {
                while (!operatorStack.isEmpty()
                        && operatorStack.peek() != '('
                        && shouldPopOperator(operatorStack.peek(), symbol)) {
                    reversedPrefix.append(operatorStack.pop());
                }
                operatorStack.push(symbol);
            }
        }

        while (!operatorStack.isEmpty()) {
            reversedPrefix.append(operatorStack.pop());
        }
        return reversedPrefix.reverse().toString();
    }

    public static void main(String[] args) {
        String infixExpression = "A+B*(C^D-E)^(F+G*H)-I";
        System.out.println("Infix  : " + infixExpression);
        System.out.println("Prefix : " + convert(infixExpression));
    }
}

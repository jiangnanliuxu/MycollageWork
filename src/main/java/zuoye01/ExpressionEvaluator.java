package zuoye01;

import java.util.*;

public class ExpressionEvaluator {

    // 运算符优先级
    static int priority(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        return 0;
    }

    // 中缀转后缀
    static String infixToPostfix(String infix) {
        StringBuilder postfix = new StringBuilder();
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);

            if (c >= '0' && c <= '9') {  // 数字直接输出
                postfix.append(c);
            }
            else if (c == '(') {
                stack.push(c);
            }
            else if (c == ')') {
                while (stack.peek() != '(') {
                    postfix.append(stack.pop());
                }
                stack.pop();  // 弹出 '('
            }
            else if (c == '+' || c == '-' || c == '*' || c == '/') {
                while (!stack.isEmpty() && priority(stack.peek()) >= priority(c)) {
                    postfix.append(stack.pop());
                }
                stack.push(c);
            }
        }

        while (!stack.isEmpty()) {
            postfix.append(stack.pop());
        }

        return postfix.toString();
    }

    // 后缀求值
    static int evaluatePostfix(String postfix) {
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < postfix.length(); i++) {
            char c = postfix.charAt(i);

            if (c >= '0' && c <= '9') {  // 数字入栈
                stack.push(c - '0');
            }
            else {  // 运算符：弹出两个数计算
                int b = stack.pop();
                int a = stack.pop();
                int result = 0;

                switch (c) {
                    case '+': result = a + b; break;
                    case '-': result = a - b; break;
                    case '*': result = a * b; break;
                    case '/': result = a / b; break;
                }
                stack.push(result);
            }
        }

        return stack.pop();
    }

    public static void main(String[] args) {
        // 固定测试数据

        String[] testExpressions = {
                "(1+2)*3",
                "1+2*3",
                "4+2*3-5",
                "9/3+2*4",
                "(5+2)*(8-3)",
                "1+((2+3)*4)-5"
        };

        // 轮流输出每个测试数据的结果
        System.out.println("========== 表达式求值测试 ==========\n");

        for (int i = 0; i < testExpressions.length; i++) {
            String infix = testExpressions[i];

            System.out.println("测试" + (i + 1) + ":");
            System.out.println("  中缀表达式: " + infix);

            String postfix = infixToPostfix(infix);
            System.out.println("  后缀表达式: " + postfix);

            int result = evaluatePostfix(postfix);
            System.out.println("  计算结果: " + result);
            System.out.println();
        }
    }
}

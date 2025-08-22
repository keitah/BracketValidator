package me.keita;

import java.util.Scanner;
import java.util.Stack;

public class BracketValidator {
    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if ((c == ')' && top != '(') ||
                        (c == ']' && top != '[') ||
                        (c == '}' && top != '{')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    public static boolean containsOnlyBrackets(String s) {
        return s.matches("[()\\[\\]{}]*"); // регулярка: только скобки
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Введите строку со скобками (или напишите 'stop' для выхода):");

            while (true) {
                System.out.print("> ");
                String input = scanner.nextLine();

                if (input.equalsIgnoreCase("stop")) {
                    System.out.println("Программа завершена.");
                    break;
                }

                if (!containsOnlyBrackets(input)) {
                    System.out.println("Ошибка: можно вводить только скобки (), [], {}. Попробуйте снова.");
                    continue; // возвращаемся к запросу
                }

                boolean result = isValid(input);
                System.out.println("Результат: строка " + (result ? "корректна" : "некорректна"));
            }
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
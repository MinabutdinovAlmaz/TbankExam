import java.util.Arrays;
import java.util.Scanner;

public class ex1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.next();

        // Проверка на пустую строку
        if (input.isEmpty()) {
            System.out.println("0");
            return;
        }

        char[] digits = input.toCharArray();
        Arrays.sort(digits);

        // Обработка случая, когда все цифры нулевые
        if (digits[digits.length - 1] == '0') {
            System.out.println("0");
            return;
        }

        // Если первая цифра не ноль - просто выводим
        if (digits[0] != '0') {
            System.out.println(new String(digits));
            return;
        }

        // Ищем первую ненулевую цифру
        int firstNonZero = -1;
        for (int i = 0; i < digits.length; i++) {
            if (digits[i] != '0') {
                firstNonZero = i;
                break;
            }
        }

        // Собираем результат с минимальной ненулевой цифрой в начале
        StringBuilder result = new StringBuilder();
        result.append(digits[firstNonZero]); // Ставим первую ненулевую цифру

        // Добавляем все оставшиеся цифры, пропуская найденную ненулевую
        for (int i = 0; i < digits.length; i++) {
            if (i != firstNonZero) {
                result.append(digits[i]);
            }
        }

        System.out.println(result.toString());
    }
}
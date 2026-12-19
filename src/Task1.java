import java.util.Scanner;

public class Task1 {
    static int callCount = 0; // Счётчик вызовов рекурсии

    // Рекурсивная функция: сумма цифр числа n в системе с основанием b
    public static int sumDigits(int n, int b) {
        callCount++;
        if (n == 0) {
            return 0;
        }
        return (n % b) + sumDigits(n / b, b);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Читаем input: два числа n и b (например: 9045 10)
        int n = scanner.nextInt();
        int b = scanner.nextInt();

        int result = sumDigits(n, b);

        // Выводим output
        System.out.println(result);
        // Если нужно вывести количество вызовов (уточни у преподавателя формат):
        // System.out.println("Calls: " + callCount);
    }
}


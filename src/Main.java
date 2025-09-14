import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Информация о разработчике");
            System.out.println("2. Поиск простых чисел");
            System.out.println("3. Выход");
            System.out.print("Выберите опцию (1-3): ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    showDeveloperInfo();
                    break;
                case 2:
                    findPrimeNumbers(scanner);
                    break;
                case 3:
                    System.out.println("Выход из программы...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
    }

    // Метод для отображения информации о разработчике
    public static void showDeveloperInfo() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите имя разработчика:");
        String developerName = scanner.nextLine();

        LocalDateTime assignmentReceived = LocalDateTime.now();

        LocalDateTime assignmentCompleted = LocalDateTime.now();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

        System.out.println("\n=== ИНФОРМАЦИЯ О РАЗРАБОТЧИКЕ ===");
        System.out.println("Фамилия разработчика: " + developerName);
        System.out.println("Дата и время получения задания: " + assignmentReceived.format(formatter));
        System.out.println("Дата и время сдачи задания: " + assignmentCompleted.format(formatter));
    }

    // Метод для поиска простых чисел
    public static void findPrimeNumbers(Scanner scanner) {
        System.out.println("\n=== ПОИСК ПРОСТЫХ ЧИСЕЛ ===");

        System.out.print("Введите количество чисел (n): ");
        int n = scanner.nextInt();

        int[] numbers = new int[n];

        System.out.println("Введите " + n + " целых чисел:");
        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }

        // Поиск и вывод простых чисел
        System.out.println("\nПростые числа:");
        boolean foundPrimes = false;

        for (int number : numbers) {
            if (isPrime(number)) {
                System.out.print(number + " ");
                foundPrimes = true;
            }
        }

        // Если простых чисел не найдено
        if (!foundPrimes) {
            System.out.println("Простых чисел не найдено.");
        }
    }

    // Метод для проверки, является ли число простым
    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        if (number == 2) {
            return true;
        }
        if (number % 2 == 0) {
            return false;
        }

        for (int i = 3; i <= Math.sqrt(number); i += 2) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }
}
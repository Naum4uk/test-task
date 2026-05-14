import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] argsS) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int targetNumber = random.nextInt(100) + 1;
        int attempts = 0;

        int bestScore = Integer.MAX_VALUE;

        System.out.println("Компьютер загадал числа от 1 до 100. Попробуй угадать!");

        boolean win = false;
        while (win == false) {

            /*System.out.print("Введите число:");
            int userGuess = scanner.nextInt();
            attempts++;*/
            System.out.println("Введите число или команду:");
            String input = scanner.next();

            if(input.equalsIgnoreCase("RESULT")) {
                System.out.println("Текущее количество попыток: " + attempts);
                if (bestScore == Integer.MAX_VALUE) {
                    System.out.println("Лучшая игра: побед еще не было.");
                } else {
                    System.out.println("Лучший результат (минимум попыток);" + bestScore);
                }
                continue;
            }
            int userGuess = Integer.parseInt(input);
            attempts++;

            if (userGuess == targetNumber) {
                System.out.println("Вы угадали!");
                System.out.println("Количество попыток: " + attempts);
                System.out.println("Загаданное число: " + targetNumber);
                win = true;
                if (attempts < bestScore) {
                    bestScore = attempts;
                    System.out.println("Это новый лучший результат:" + bestScore);
                }
            } else if (userGuess < targetNumber) {
                System.out.println("Я сам в шоке, но, загаданное число больше, брат");
            } else {
                System.out.println("Не ожидал от тебя такого. Загаданное число меньше, брат");
            }
        } scanner.close();



    }
}


















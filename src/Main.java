import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int bestScore = Integer.MAX_VALUE;


        System.out.println(" Игра кинуть кости. Угадайте число от 1 до 100. Команды: 'result' — статистика, 'exit' — выход.");

        while (true) {
            int xNumber = random.nextInt(100) + 1;
            int attempts = 0;
            System.out.println("\nСпаси мой жесткий диск отгадай число от 1 до 100 Брат");

            while (true) {
                System.out.print("Дерзай бро ");
                String input = scanner.nextLine().trim();

                 if (input.equalsIgnoreCase("result")) {
                    System.out.println("Текущая игра: " + attempts + " попыток");
                    System.out.println("Рекорд: " + (bestScore == Integer.MAX_VALUE ? "ещё нет" : bestScore + " попыток"));
                    continue;
                }

                if (input.equalsIgnoreCase("exit")) {
                    System.out.println("До встречи Брат");
                    scanner.close();
                    return;
                }

                  try {
                    int number = Integer.parseInt(input);
                    attempts++;
                    if (number<1  || number>100  ){
                        System.out.println ("Бро ты губишь меня. От 1 до 100");
                    continue;}
                    if (number < xNumber) {
                        System.out.println("Я сам в шоке, но, загаданное число больше, брат");
                    } else if (number > xNumber) {
                        System.out.println("Не ожидал от тебя такого. Загаданное число меньше, брат");
                    } else {
                        System.out.println("Брат ты спас меня!!! Число: " + xNumber + ". Попыток: " + attempts);

                        // Обновляем рекорд
                        if (attempts < bestScore) {
                            bestScore = attempts;
                            System.out.println("Новый рекорд!");
                        }
                        break;  // Завершаем текущую игру
                    }
                } catch (NumberFormatException e)  {
                    System.out.println("Бро ты хочешь моей смерти. Введи число от 1 до 100, 'result' или 'exit'.");
                }
            }
        }
    }
}















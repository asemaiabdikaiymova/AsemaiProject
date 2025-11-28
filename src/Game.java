import java.util.Random;
import java.util.Scanner;

public class Game {
    Scanner sc = new Scanner(System.in);
    Random rnd = new Random();

    int maxNum = 100;
    int maxTries = 10; //доп функция

    // главный метод который все запускает
    public void startGame() {
        System.out.println("=================================");
        System.out.println("       ИГРА: УГАДАЙ ЧИСЛО       ");
        System.out.println("=================================");
        System.out.println("Компьютер загадывает число от 1 до 100");
        System.out.println("У тебя 10 попыток чтобы угадать");
        System.out.println("---------------------------------");
        boolean playing = true;
        while (playing) {
            playGame();  // играем один раз

            // спрашиваем хочет ли еще играть
            System.out.println();
            System.out.print("Сыграем еще? (да/нет): ");
            String ans = sc.next().toLowerCase();  // переводим в нижний регистр

            if (ans.equals("нет") || ans.equals("н") || ans.equals("n")) {
                playing = false;
            }
        }
        System.out.println("Пока! Заходи еще!");
    }

    // метод где происходит угадывание
    void playGame() { //playRound
        int secret = rnd.nextInt(maxNum) + 1;
        int tries = 0;
        boolean win = false;
        System.out.println();
        System.out.println("Я загадал число, попробуй угадать!");
        while (tries < maxTries && !win) {
            System.out.print("Твоя догадка: ");
            int guess = getNumberFromUser();
            tries++;

            if (guess == secret) {
                win = true;
                System.out.println("ПОЗДРАВЛЯЮ! Ты угадал! Это было число " + secret);
                System.out.println("Попыток потрачено: " + tries);
            }
            else if (guess < secret) {
                System.out.println("Мое число больше");
            }
            else {
                System.out.println("Мое число меньше");
            }

            // показываем сколько попыток осталось
            if (!win && tries < maxTries) {
                System.out.println("Осталось попыток: " + (maxTries - tries));
            }
        }
        if (!win) {
            System.out.println("Увы, попытки кончились. Я загадал " + secret);
        }
    }

    // метод для получения числа от пользователя
    // усли пользователь вводит "abc" (буквы вместо числа)
    int getNumberFromUser() {
        // ждем пока пользователь введет нормальное число
        while (!sc.hasNextInt()) {
            System.out.print("Эй, введи нормальное число: ");
            sc.next(); //  вот это убирает "abc" из сканера
        }

        int num = sc.nextInt();
        // проверяем что число в правильном диапазоне
        if (num < 1 || num > maxNum) {
            System.out.print("Число должно быть от 1 до " + maxNum + ". Введи еще раз: ");
            return getNumberFromUser(); // рекурсия чтоб снова спросить
        }

        return num;
    }
}

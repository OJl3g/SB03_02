package com.example.sb03_02.service;

import com.example.sb03_02.Player;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.Scanner;

@Service
public class PlayerService {

    private final Player player = new Player();
    private final Random random = new Random();
    private final Scanner scanner = new Scanner(System.in);

    public boolean playRound() {
        System.out.println("Ваш баланс: " + player.getBalance() + ". Введите сумму ставки: ");
        int bet = scanner.nextInt();

        if (bet > player.getBalance() || bet <= 0) {
            System.out.println("Недопустимая ставка!");
            return true;
        }

        System.out.println("Введите число от 1 до 10: ");
        int userNumber = scanner.nextInt();

        if (userNumber < 1 || userNumber > 10) {
            System.out.println("Число должно быть от 1 до 10!");
            return true;
        }

        int randomNumber = random.nextInt(10) + 1;
        System.out.println("Сгенерировано число: " + randomNumber);

        if (userNumber == randomNumber) {
            int win = bet * 2;
            player.setBalance(player.getBalance() + win);
            System.out.println("Вы победили! Выигрыш: " + win + ". Новый баланс: " + player.getBalance());
        } else {
            player.setBalance(player.getBalance() - bet);
            System.out.println("Вы проиграли! Списано: " + bet + ". Остаток: " + player.getBalance());
        }

        if (player.getBalance() <= 0) {
            System.out.println("Баланс закончился. Игра окончена.");
            return false;
        }

        System.out.println("Продолжить игру? (да/нет): ");
        String answer = scanner.next();
        return answer.equalsIgnoreCase("да") || answer.equalsIgnoreCase("yes") || answer.equalsIgnoreCase("y");
    }
}




package com.example.sb03_02;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.example.sb03_02.service.PlayerService;

@SpringBootApplication
public class Sb0302Application {

    public static void main(String[] args) {
        SpringApplication.run(Sb0302Application.class, args);
    }

    @Bean
    public CommandLineRunner runGame(PlayerService playerService) {
        return args -> {
            System.out.println("=== Добро пожаловать в игру 'Угадай число' ===");
            System.out.println("У вас 1000 монет. Угадайте число от 1 до 10 и удвойте ставку!");

            while (playerService.playRound()){

            }

            System.out.println("Спасибо за игру!");
        };
    }

}

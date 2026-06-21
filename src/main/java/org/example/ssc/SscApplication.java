package org.example.ssc;

import lombok.RequiredArgsConstructor;
import org.example.ssc.assignment.service.RleService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Profile;

import java.util.Scanner;

import static org.example.ssc.assignment.constants.RleConstants.*;

@Profile("cli")
@RequiredArgsConstructor
@SpringBootApplication
public class SscApplication implements CommandLineRunner {

    private final RleService rleService;

    public static void main(String[] args) {
        SpringApplication.run(SscApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        try (Scanner scanner = new Scanner(System.in)) {
            processInputLoop(scanner);
        }

    }

    private void processInputLoop(Scanner scanner) {
        while (true) {
            System.out.println(WELCOME_PROMPT);

            String userInput = scanner.nextLine();

            if (isExitCommand(userInput)) {
                System.out.println(EXIT_MESSAGE);
                break;
            }

            handleInput(userInput);
        }
    }

    private void handleInput(String input) {
        try {
            String encodedResult = rleService.encode(input);
            System.out.println("Encoded output: " + encodedResult);
        } catch (IllegalArgumentException e) {
            System.out.printf(INVALID_INPUT_MESSAGE, e.getMessage());
        } catch (Exception e) {
            System.out.printf(UNEXPECTED_ERROR_MESSAGE, e.getMessage());
        }
    }

    private boolean isExitCommand(String input) {
        return EXIT.equalsIgnoreCase(input);
    }
}

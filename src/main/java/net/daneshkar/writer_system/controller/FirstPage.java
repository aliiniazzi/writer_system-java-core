package net.daneshkar.writer_system.controller;

import net.daneshkar.writer_system.exeption.BusinessException;

import java.util.Scanner;

public class FirstPage {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // select storage
        StorageSelectionPage.select(scanner);

        boolean running = true;

        while (running) {

            System.out.println("\n===== Writer System =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            try {

                int choice =
                        Integer.parseInt(
                                scanner.nextLine()
                        );

                switch (choice) {

                    case 1 -> {
                        try {
                            RegisterPage.register(scanner);
                        } catch (BusinessException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    case 2 -> {
                        try {
                            LoginPage.login(scanner);
                            MainMenu.show(scanner);
                        } catch (BusinessException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    case 3 -> {
                        running = false;
                        System.out.println("Goodbye!");
                    }

                    default ->
                            System.out.println("Invalid choice");
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a number."
                );
            }
        }

        scanner.close();
    }
}
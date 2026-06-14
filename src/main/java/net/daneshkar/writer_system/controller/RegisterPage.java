package net.daneshkar.writer_system.controller;

import net.daneshkar.writer_system.config.ApplicationContext;
import net.daneshkar.writer_system.entity.Author;

import java.util.Scanner;

public class RegisterPage {

    public static void register(Scanner scanner) {

        System.out.println("First Name:");
        String firstName = scanner.nextLine();

        System.out.println("Last Name:");
        String lastName = scanner.nextLine();

        System.out.println("Username:");
        String username = scanner.nextLine();

        System.out.println("Password:");
        String password = scanner.nextLine();

        System.out.println("Confirm Password:");
        String confirmPassword = scanner.nextLine();

        if (!password.equals(confirmPassword)) {
            throw new RuntimeException("Passwords do not match.");
        }

        Author author =
                new Author(
                        firstName,
                        lastName,
                        username,
                        password
                );

        ApplicationContext
                .getAuthorService()
                .addAuthor(author);

        System.out.println("Register successful.");
    }
}
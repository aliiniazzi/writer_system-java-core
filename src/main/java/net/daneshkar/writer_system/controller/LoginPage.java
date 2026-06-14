package net.daneshkar.writer_system.controller;

import net.daneshkar.writer_system.config.ApplicationContext;
import net.daneshkar.writer_system.entity.Author;

import java.util.Scanner;

public class LoginPage {

    public static void login(Scanner scanner) {

        System.out.println("Username:");
        String username = scanner.nextLine();

        System.out.println("Password:");
        String password = scanner.nextLine();

        Author author =
                ApplicationContext
                        .getAuthorService()
                        .login(username, password);

        ApplicationContext.setLoggedInAuthor(author);

        System.out.println(
                "Welcome "
                        + author.getFirstName()
                        + " "
                        + author.getLastName()
        );
    }
}
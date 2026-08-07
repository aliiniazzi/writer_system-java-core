package net.daneshkar.writer_system.controller;

import net.daneshkar.writer_system.config.ApplicationContext;
import net.daneshkar.writer_system.enums.StorageType;

import java.util.Scanner;

public class StorageSelectionPage {

    public static void select(Scanner scanner) {

        System.out.println("\n===== Storage Configuration =====");
        System.out.println("Where do you want to store your data?");
        System.out.println("1. Memory");
        System.out.println("2. File");
        System.out.println("3. Database");

        while (true) {

            System.out.print("Choose storage: ");

            String input = scanner.nextLine();

            try {

                int choice = Integer.parseInt(input);

                StorageType storageType;

                switch (choice) {

                    case 1:
                        storageType = StorageType.MEMORY;
                        break;

                    case 2:
                        storageType = StorageType.FILE;
                        break;

                    case 3:
                        storageType = StorageType.JDBC;
                        break;

                    default:
                        System.out.println(
                                "Invalid choice. Please choose 1, 2 or 3."
                        );
                        continue;
                }

                ApplicationContext.initialize(storageType);

                System.out.println(
                        "Storage selected: " + storageType
                );

                return;

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a number."
                );
            }
        }
    }
}
package net.daneshkar.writer_system.controller;

import net.daneshkar.writer_system.config.ApplicationContext;
import net.daneshkar.writer_system.entity.Article;
import net.daneshkar.writer_system.entity.Author;
import net.daneshkar.writer_system.entity.Category;
import net.daneshkar.writer_system.enums.ArticleStatus;

import java.util.Scanner;

public class MainMenu {

    public static void show(Scanner scanner) {

        boolean running = true;

        while (running) {

            printMenu();

            try {

                int choice =
                        Integer.parseInt(
                                scanner.nextLine());

                switch (choice) {

                    case 1 -> createCategory(scanner);

                    case 2 -> listCategories();

                    case 3 -> createArticle(scanner);

                    case 4 -> myArticles();

                    case 5 -> allArticles();

                    case 6 -> publishArticle(scanner);

                    case 7 -> myPublishedArticles();

                    case 8 -> allPublishedArticles();

                    case 9 -> deleteArticle(scanner);

                    case 10 -> {
                        ApplicationContext.setLoggedInAuthor(null);
                        running = false;
                    }

                    default ->
                            System.out.println("Invalid choice");
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void printMenu() {

        System.out.println("\n===== Main Menu =====");

        System.out.println("1. Create Category");
        System.out.println("2. List Categories");

        System.out.println("3. Create Article");
        System.out.println("4. My Articles");
        System.out.println("5. All Articles");

        System.out.println("6. Publish Article");

        System.out.println("7. My Published Articles");
        System.out.println("8. All Published Articles");

        System.out.println("9. Delete Article");

        System.out.println("10. Logout");
    }

    private static void createCategory(
            Scanner scanner) {

        System.out.println("Category Title:");

        String title =
                scanner.nextLine();

        ApplicationContext
                .getCategoryService()
                .addCategory(
                        new Category(title));

        System.out.println(
                "Category created.");
    }

    private static void listCategories() {

        ApplicationContext
                .getCategoryService()
                .findAll()
                .forEach(System.out::println);
    }

    private static void createArticle(
            Scanner scanner) {

        System.out.println("Title:");
        String title =
                scanner.nextLine();

        System.out.println("Content:");
        String content =
                scanner.nextLine();

        System.out.println(
                "\nAvailable Categories:");

        listCategories();

        System.out.println(
                "Category Id:");

        Long categoryId =
                Long.parseLong(
                        scanner.nextLine());

        Category category =
                ApplicationContext
                        .getCategoryService()
                        .findById(categoryId);

        Author author =
                ApplicationContext.getLoggedInAuthor();

        Article article =
                new Article(
                        title,
                        content,
                        category,
                        ArticleStatus.DRAFT,
                        author
                );

        ApplicationContext
                .getArticleService()
                .addArticle(article);

        System.out.println(
                "Article created.");
    }

    private static void myArticles() {

        Long authorId =
                ApplicationContext.getLoggedInAuthor().getId();

        ApplicationContext
                .getArticleService()
                .findAllArticles(authorId)
                .forEach(System.out::println);
    }

    private static void allArticles() {

        ApplicationContext
                .getArticleService()
                .findAllArticles()
                .forEach(System.out::println);
    }

    private static void publishArticle(
            Scanner scanner) {

        System.out.println(
                "Article Id:");

        Long articleId =
                Long.parseLong(
                        scanner.nextLine());

        Article article =
                ApplicationContext
                        .getArticleService()
                        .findArticleById(articleId);

        article.setStatus(
                ArticleStatus.PUBLISHED);

        System.out.println(
                "Article published.");
    }

    private static void myPublishedArticles() {

        Long authorId =
                ApplicationContext.getLoggedInAuthor().getId();

        ApplicationContext
                .getArticleService()
                .listOfPublished(authorId)
                .forEach(System.out::println);
    }

    private static void allPublishedArticles() {

        ApplicationContext
                .getArticleService()
                .listOfAllPublished()
                .forEach(System.out::println);
    }

    private static void deleteArticle(
            Scanner scanner) {

        System.out.println(
                "Article Id:");

        Long articleId =
                Long.parseLong(
                        scanner.nextLine());

        ApplicationContext
                .getArticleService()
                .removeArticle(articleId);

        System.out.println(
                "Article deleted.");
    }
}
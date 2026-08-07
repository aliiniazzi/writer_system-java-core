package net.daneshkar.writer_system.config;

import net.daneshkar.writer_system.data_base.Database;
import net.daneshkar.writer_system.entity.Article;
import net.daneshkar.writer_system.entity.Author;
import net.daneshkar.writer_system.entity.Category;
import net.daneshkar.writer_system.enums.StorageType;
import net.daneshkar.writer_system.repository.ArticleRepository;
import net.daneshkar.writer_system.repository.AuthorRepository;
import net.daneshkar.writer_system.repository.CategoryRepository;
import net.daneshkar.writer_system.repository.base.FileRepository;
import net.daneshkar.writer_system.repository.base.InMemoryRepository;
import net.daneshkar.writer_system.repository.base.JdbcRepository;
import net.daneshkar.writer_system.repository.base.Persistence;
import net.daneshkar.writer_system.service.ArticleService;
import net.daneshkar.writer_system.service.AuthorService;
import net.daneshkar.writer_system.service.CategoryService;
import net.daneshkar.writer_system.service.impl.ArticleServiceImpl;
import net.daneshkar.writer_system.service.impl.AuthorServiceImpl;
import net.daneshkar.writer_system.service.impl.CategoryServiceImpl;

import java.nio.file.Path;
import java.nio.file.Paths;

public class ApplicationContext {

    // =========================
    // Application state
    // =========================

    private static StorageType storageType;

    private static Author loggedInAuthor;

    // =========================
    // Repositories
    // =========================

    private static AuthorRepository authorRepository;
    private static ArticleRepository articleRepository;
    private static CategoryRepository categoryRepository;

    // =========================
    // Services
    // =========================

    private static AuthorService authorService;
    private static ArticleService articleService;
    private static CategoryService categoryService;

    // =========================
    // In-Memory databases
    // =========================

    private static final Database<Author> AUTHOR_DB =
            new Database<>();

    private static final Database<Article> ARTICLE_DB =
            new Database<>();

    private static final Database<Category> CATEGORY_DB =
            new Database<>();

    // =========================
    // File paths
    // =========================

    private static final Path AUTHOR_PATH =
            Paths.get(
                    System.getProperty("user.home"),
                    "Desktop",
                    "AUTHOR.db"
            );

    private static final Path ARTICLE_PATH =
            Paths.get(
                    System.getProperty("user.home"),
                    "Desktop",
                    "ARTICLE.db"
            );

    private static final Path CATEGORY_PATH =
            Paths.get(
                    System.getProperty("user.home"),
                    "Desktop",
                    "CATEGORY.db"
            );


    // =========================================================
    // Initialization
    // =========================================================

    public static void initialize(StorageType type) {

        if (storageType != null) {
            throw new IllegalStateException(
                    "ApplicationContext is already initialized."
            );
        }

        storageType = type;

        System.out.println(
                "Storage initialized: " + storageType
        );
    }


    // =========================================================
    // Persistence creation
    // =========================================================

    private static Persistence<Author> createAuthorPersistence() {

        switch (storageType) {

            case MEMORY:
                return new InMemoryRepository<>(AUTHOR_DB);

            case FILE:
                return new FileRepository<>(AUTHOR_PATH);

            case JDBC:
                return new JdbcRepository<>();

            default:
                throw new IllegalStateException(
                        "Unsupported storage type: " + storageType
                );
        }
    }


    private static Persistence<Article> createArticlePersistence() {

        switch (storageType) {

            case MEMORY:
                return new InMemoryRepository<>(ARTICLE_DB);

            case FILE:
                return new FileRepository<>(ARTICLE_PATH);

            case JDBC:
                return new JdbcRepository<>();

            default:
                throw new IllegalStateException(
                        "Unsupported storage type: " + storageType
                );
        }
    }


    private static Persistence<Category> createCategoryPersistence() {

        switch (storageType) {

            case MEMORY:
                return new InMemoryRepository<>(CATEGORY_DB);

            case FILE:
                return new FileRepository<>(CATEGORY_PATH);

            case JDBC:
                return new JdbcRepository<>();

            default:
                throw new IllegalStateException(
                        "Unsupported storage type: " + storageType
                );
        }
    }


    // =========================================================
    // Repositories
    // =========================================================

    public static AuthorRepository getAuthorRepo() {

        if (authorRepository == null) {

            authorRepository =
                    new AuthorRepository(
                            createAuthorPersistence()
                    );
        }

        return authorRepository;
    }


    public static ArticleRepository getArticleRepo() {

        if (articleRepository == null) {

            articleRepository =
                    new ArticleRepository(
                            createArticlePersistence()
                    );
        }

        return articleRepository;
    }


    public static CategoryRepository getCategoryRepo() {

        if (categoryRepository == null) {

            categoryRepository =
                    new CategoryRepository(
                            createCategoryPersistence()
                    );
        }

        return categoryRepository;
    }


    // =========================================================
    // Services
    // =========================================================

    public static AuthorService getAuthorService() {

        if (authorService == null) {

            authorService =
                    new AuthorServiceImpl(
                            getAuthorRepo()
                    );
        }

        return authorService;
    }


    public static ArticleService getArticleService() {

        if (articleService == null) {

            articleService =
                    new ArticleServiceImpl(
                            getArticleRepo(),
                            getAuthorService()
                    );
        }

        return articleService;
    }


    public static CategoryService getCategoryService() {

        if (categoryService == null) {

            categoryService =
                    new CategoryServiceImpl(
                            getCategoryRepo()
                    );
        }

        return categoryService;
    }


    // =========================================================
    // Authentication / Session
    // =========================================================

    public static Author getLoggedInAuthor() {
        return loggedInAuthor;
    }


    public static void setLoggedInAuthor(Author author) {
        loggedInAuthor = author;
    }


    public static void logout() {
        loggedInAuthor = null;
    }
}
package net.daneshkar.writer_system.config;

import net.daneshkar.writer_system.data_base.Database;
import net.daneshkar.writer_system.entity.Article;
import net.daneshkar.writer_system.entity.Author;
import net.daneshkar.writer_system.entity.Category;
import net.daneshkar.writer_system.repository.ArticleRepository;
import net.daneshkar.writer_system.repository.AuthorRepository;
import net.daneshkar.writer_system.repository.CategoryRepository;
import net.daneshkar.writer_system.service.ArticleService;
import net.daneshkar.writer_system.service.AuthorService;
import net.daneshkar.writer_system.service.CategoryService;
import net.daneshkar.writer_system.service.impl.ArticleServiceImpl;
import net.daneshkar.writer_system.service.impl.AuthorServiceImpl;
import net.daneshkar.writer_system.service.impl.CategoryServiceImpl;

public class ApplicationContext {

    private static Author loggedInAuthor;
    private static AuthorRepository authorRepository;
    private static ArticleRepository articleRepository;
    private static CategoryRepository categoryRepository;
    private static AuthorService authorService;
    private static ArticleService articleService;
    private static CategoryService categoryService;
    private static final Database<Author> AUTHOR_DB = new Database<>();
    private static final Database<Article> ARTICLE_DB = new Database<>();
    private static final Database<Category> CATEGORY_DB = new Database<>();



//    public static <E> Database<E> getDataBase(Class<E> type) {
//        return new Database<>();
//    }

    public static AuthorRepository getAuthorRepo() {
        if (authorRepository == null)
            authorRepository = new AuthorRepository(AUTHOR_DB);

        return authorRepository;
    }

    public static ArticleRepository getArticleRepo() {
        if (articleRepository == null)
            articleRepository = new ArticleRepository(ARTICLE_DB);

        return articleRepository;
    }

    public static CategoryRepository getCategoryRepo() {
        if (categoryRepository == null)
            categoryRepository = new CategoryRepository(CATEGORY_DB);

        return categoryRepository;
    }

    public static AuthorService getAuthorService() {
        if (authorService == null)
            authorService = new AuthorServiceImpl(getAuthorRepo());

        return authorService;
    }

    public static ArticleService getArticleService() {
        if (articleService == null)
            articleService =
                    new ArticleServiceImpl(
                            getArticleRepo(),
                            getAuthorService()
                    );

        return articleService;
    }

    public static CategoryService getCategoryService() {
        if (categoryService == null)
            categoryService =
                    new CategoryServiceImpl(getCategoryRepo());

        return categoryService;
    }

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

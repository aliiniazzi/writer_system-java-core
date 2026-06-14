package net.daneshkar.writer_system.repository;


import net.daneshkar.writer_system.data_base.Database;
import net.daneshkar.writer_system.entity.Article;
import net.daneshkar.writer_system.entity.Author;
import net.daneshkar.writer_system.repository.base.BaseRepositoryImpl;

import java.util.Optional;

public class ArticleRepository extends BaseRepositoryImpl<Article> {
    public ArticleRepository(Database<Article> entities) {
        super(entities);
    }

    public Optional<Article> findByTitleAndContentAndAuthor(String title, String content, Author author) {
        return super.getDatabase().table
                .stream()
                .filter(article ->
                        article.getTitle().equals(title)
                                && article.getContent().equals(content)
                                && article.getAuthor().equals(author))
                .findFirst();
    }
}

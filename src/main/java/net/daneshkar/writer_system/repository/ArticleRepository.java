package net.daneshkar.writer_system.repository;


import net.daneshkar.writer_system.entity.Article;
import net.daneshkar.writer_system.entity.Author;
import net.daneshkar.writer_system.repository.base.Persistence;
import net.daneshkar.writer_system.repository.base.PersistenceImpl;

import java.util.Optional;

public class ArticleRepository extends PersistenceImpl<Article> {

    public ArticleRepository(Persistence<Article> persistence) {
        super(persistence);
    }

    public Optional<Article> findByTitleAndContentAndAuthor(String title, String content, Author author) {
        return findAll()
                .stream()
                .filter(article ->
                        article.getTitle().equals(title)
                                && article.getContent().equals(content)
                                && article.getAuthor().equals(author))
                .findFirst();
    }
}

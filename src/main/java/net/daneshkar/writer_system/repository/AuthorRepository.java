package net.daneshkar.writer_system.repository;


import net.daneshkar.writer_system.data_base.Database;
import net.daneshkar.writer_system.entity.Author;
import net.daneshkar.writer_system.repository.base.BaseRepositoryImpl;

import java.util.Optional;

public class AuthorRepository extends BaseRepositoryImpl<Author> {
    public AuthorRepository(Database<Author> entities) {
        super(entities);
    }

    public Optional<Author> findAuthorByArticleId(Long articleId) {
        return super.getDatabase().table
                .stream()
                .filter(author ->
                        author.getArticles()
                                .stream()
                                .anyMatch(article ->
                                        article.getId().equals(articleId)))
                .findFirst();
    }

    public Optional<Author> findByUsername(String username) {

        return getDatabase().table
                .stream()
                .filter(author ->
                        author.getUsername().equals(username))
                .findFirst();
    }
}

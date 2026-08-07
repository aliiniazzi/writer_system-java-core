package net.daneshkar.writer_system.repository;


import net.daneshkar.writer_system.entity.Author;
import net.daneshkar.writer_system.repository.base.Persistence;
import net.daneshkar.writer_system.repository.base.PersistenceImpl;

import java.util.Optional;

public class AuthorRepository extends PersistenceImpl<Author> {


    public AuthorRepository(Persistence<Author> persistence) {
        super(persistence);
    }

    public Optional<Author> findAuthorByArticleId(Long articleId) {
        return findAll()
                .stream()
                .filter(author ->
                        author.getArticles()
                                .stream()
                                .anyMatch(article ->
                                        article.getId().equals(articleId)))
                .findFirst();
    }

    public Optional<Author> findByUsername(String username) {

        return findAll()
                .stream()
                .filter(author ->
                        author.getUsername().equals(username))
                .findFirst();
    }
}

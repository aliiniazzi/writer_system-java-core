package net.daneshkar.writer_system.service.impl;

import net.daneshkar.writer_system.entity.Article;
import net.daneshkar.writer_system.entity.Author;
import net.daneshkar.writer_system.enums.ArticleStatus;
import net.daneshkar.writer_system.exeption.BusinessException;
import net.daneshkar.writer_system.repository.ArticleRepository;
import net.daneshkar.writer_system.repository.AuthorRepository;
import net.daneshkar.writer_system.repository.base.BaseRepositoryImpl;
import net.daneshkar.writer_system.service.ArticleService;
import net.daneshkar.writer_system.service.AuthorService;
import java.util.List;
import java.util.Set;

public class AuthorServiceImpl implements AuthorService {
    // dependency injection
    private final AuthorRepository repository;

    // constructor
    public AuthorServiceImpl(AuthorRepository repository) {
        this.repository = repository;
    }


    @Override
    public Boolean addAuthor(Author author) {

        boolean exists = repository.findAll().stream().anyMatch(a -> a.getUsername().equals(author.getUsername()));

        if (exists) {
            throw new BusinessException("username.already.exists");
        }

        return repository.save(author);
    }


    @Override
    public Boolean deleteAuthor(Long id) {
        return repository.delete(id);
    }

    @Override
    public Author findById(Long id) throws BusinessException {
        return repository.findById(id).orElseThrow(() -> new BusinessException("Author.not.found"));
    }

    @Override
    public Set<Author> findAll() {
        return repository.findAll();
    }

    @Override
    public Author findAuthorByArticleId(Long articleId) {
        return repository.findAuthorByArticleId(articleId).orElseThrow(() -> new BusinessException("Author.not.found"));
    }

    @Override
    public Author login(String username, String password) throws BusinessException {

        Author author = repository.findByUsername(username).orElseThrow(() -> new BusinessException("invalid.username.or.password"));

        if (!author.getPassword().equals(password)) {
            throw new BusinessException("invalid.username.or.password");
        }

        return author;
    }
}

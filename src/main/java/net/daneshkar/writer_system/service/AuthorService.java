package net.daneshkar.writer_system.service;

import net.daneshkar.writer_system.entity.Author;
import net.daneshkar.writer_system.exeption.BusinessException;

import java.util.List;

public interface AuthorService {

    Author addAuthor(Author author);

    void deleteAuthor(Long id);

    Author findById(Long id) throws BusinessException;

    List<Author> findAll();

    Author findAuthorByArticleId(Long articleId);

    Author login(String username, String password) throws BusinessException;
}
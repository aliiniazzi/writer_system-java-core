package net.daneshkar.writer_system.service;


import net.daneshkar.writer_system.entity.Author;
import net.daneshkar.writer_system.exeption.BusinessException;

import java.util.Set;

public interface AuthorService {
    Boolean addAuthor(Author author);
    Boolean deleteAuthor(Long id);
    Author findById(Long id) throws BusinessException;
    Set<Author> findAll();
    Author findAuthorByArticleId(Long ArticleId);
    Author login(String username, String password) throws BusinessException;

}

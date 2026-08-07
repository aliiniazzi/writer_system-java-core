package net.daneshkar.writer_system.service;

import net.daneshkar.writer_system.entity.Article;
import net.daneshkar.writer_system.exeption.ArticleNotFoundException;
import net.daneshkar.writer_system.exeption.BusinessException;

import java.util.List;
import java.util.Set;

public interface ArticleService {

    Article addArticle(Article article);

    void removeArticle(Long articleId) throws BusinessException;

    Article updateArticle(Article article, Long articleId);

    Article findArticleById(Long articleId)
            throws ArticleNotFoundException;

    List<Article> listOfAllPublished()
            throws BusinessException;

    List<Article> listOfPublished(Long authorId)
            throws BusinessException;

    Set<Article> findAllArticles(Long authorId)
            throws BusinessException;

    Set<Article> findAllArticles()
            throws BusinessException;

    Boolean publishArticle(Long articleId);
}
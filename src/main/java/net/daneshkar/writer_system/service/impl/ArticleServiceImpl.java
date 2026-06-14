package net.daneshkar.writer_system.service.impl;


import net.daneshkar.writer_system.entity.Article;
import net.daneshkar.writer_system.entity.Author;
import net.daneshkar.writer_system.enums.ArticleStatus;
import net.daneshkar.writer_system.exeption.ArticleNotFoundException;
import net.daneshkar.writer_system.exeption.BusinessException;
import net.daneshkar.writer_system.repository.ArticleRepository;
import net.daneshkar.writer_system.repository.base.BaseRepositoryImpl;
import net.daneshkar.writer_system.service.ArticleService;
import net.daneshkar.writer_system.service.AuthorService;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class ArticleServiceImpl implements ArticleService {

    // dependency injection
    private final ArticleRepository repository;
    private final AuthorService authorService;

    // constructor
    public ArticleServiceImpl(ArticleRepository articleRepo, AuthorService authorService) {
        this.repository = articleRepo;
        this.authorService = authorService;
    }

    // implementation
    @Override
    public Boolean addArticle(Article article) {
        Optional<Article> byTitleAndContentAndAuthor = repository.findByTitleAndContentAndAuthor(article.getTitle(), article.getContent(), article.getAuthor());
        if (byTitleAndContentAndAuthor.isPresent()) {
            throw new BusinessException("Article.already.exists");
        }
        authorService.findById(article.getAuthor().getId()).addArticle(article);
        return repository.save(article);
    }

    @Override
    public Boolean removeArticle(Long articleId) {
        authorService.findAuthorByArticleId(articleId).getArticles().removeIf(article -> article.getId().equals(articleId));
        return repository.delete(articleId);
    }

    @Override
    public Boolean updateArticle(Article article, Long articleId) {

        Author author = authorService.findAuthorByArticleId(articleId);
        repository.delete(articleId);

        author.getArticles().removeIf(a -> a.getId().equals(articleId));
        author.addArticle(article);

        return repository.save(article);
    }

    @Override
    public Article findArticleById(Long articleId) throws ArticleNotFoundException {
        return repository.findById(articleId).orElseThrow(() -> new ArticleNotFoundException("article.not.found"));
    }

    @Override
    public List<Article> listOfAllPublished() throws BusinessException {
        return repository.findAll().stream().filter(article -> article.getStatus().equals(ArticleStatus.PUBLISHED)).toList();
    }

    @Override
    public List<Article> listOfPublished(Long authorId) throws BusinessException {
        return repository.findAll().stream().filter(article -> article.getStatus().equals(ArticleStatus.PUBLISHED) && article.getAuthor().getId().equals(authorId)).toList();
    }

    @Override
    public Set<Article> findAllArticles(Long authorId) throws BusinessException {
        return repository.findAll().stream().filter(article -> article.getAuthor().getId().equals(authorId)).collect(Collectors.toSet());
    }

    @Override
    public Set<Article> findAllArticles() throws BusinessException {
        return repository.findAll().stream().map(article -> article).collect(Collectors.toSet());
    }

    @Override
    public Boolean publishArticle(Long articleId) {
        findArticleById(articleId).setStatus(ArticleStatus.PUBLISHED);
        return true;
    }


}

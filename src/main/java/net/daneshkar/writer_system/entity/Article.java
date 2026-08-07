package net.daneshkar.writer_system.entity;


import net.daneshkar.writer_system.enums.ArticleStatus;

import java.util.Objects;

public class Article extends BaseEntity {

    // fields
    private String title;
    private String content;
    private Category category;
    private ArticleStatus status = ArticleStatus.DRAFT;
    private Author author;
    // no-args constructor
    public Article() {
    }
    // constructor
    public Article(String title, String content, Category category, ArticleStatus status, Author author) {
        this.title = title;
        this.content = content;
        this.category = category;
        this.status = status;
        this.author = author;
    }

    // Getter & Setter
    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public ArticleStatus getStatus() {
        return status;
    }

    public void setStatus(ArticleStatus status) {
        this.status = status;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Article article)) return false;
        return Objects.equals(getId(), article.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }


    @Override
    public String toString() {
        return "Article{" +
                "id=" + super.getId() + '\'' +
                "title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", category=" + category +
                ", status=" + status +
                ", author=" + author +
                '}';
    }

}

package com.example.lab06.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "title")
    private String title;
    @Column(name = "author")
    private String author;
    @Column(name = "price")
    private Double price;
    @Column(name = "published_year")
    private Integer publishedYear;
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    public Book(){}

    public Long getId() { return id; }

    public void setId(Long id) {
        this.id = id;
    }
    public String getTitle() { return title; }

    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }

    public void setAuthor(String author) { this.author = author; }

    public Double getPrice() { return price; }

    public void setPrice(Double price) { this.price = price; }

    public Integer getPublishedYear() { return publishedYear; }

    public void setPublishedYear(Integer publishedYear) { this.publishedYear = publishedYear; }

    public Category getCategory() { return category; }

    public void setCategory(Category category) { this.category = category; }
}

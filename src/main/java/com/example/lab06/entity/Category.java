package com.example.lab06.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name ="categories")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "name")
    private String name;
    @OneToMany(mappedBy = "category")
    private List<Book> books;
    public Category(){}

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {this.name = name;}
}

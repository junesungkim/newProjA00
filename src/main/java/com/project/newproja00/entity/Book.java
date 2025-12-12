package com.project.newproja00.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="title", unique = true, nullable = false, length = 45)
    private String title;
    private int price;
    private String author;
    private int pages;

    private LocalDateTime createAt;

    @PrePersist
    protected void onCreate() {
        this.createAt = LocalDateTime.now();
    }
    //책1:리뷰N
    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL)
    private List<Review> reviews;

    //책1:이미지N
    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL)
    private List<BookImage> images;

    //책1:장바구니N
    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL)
    private List<Cart> carts;
}

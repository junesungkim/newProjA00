package com.project.newproja00.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private int cost;
    private String content;
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt = new Date();

    //리뷰N:고객1
    @ManyToOne
    @JoinColumn(name = "customer_id", referencedColumnName = "id", nullable = false)
    private Customer customer;

    //리뷰N:책1
    @ManyToOne
    @JoinColumn(name="book_id", referencedColumnName = "id", nullable = false)
    private Book book;
}

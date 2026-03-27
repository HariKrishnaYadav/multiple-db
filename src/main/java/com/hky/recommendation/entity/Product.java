package com.hky.recommendation.entity;

import jakarta.persistence.*;

import lombok.Data;


@Entity
@Table(name="product")
@Data
public class Product {

    @Id
    @Column(name="id")
    private Long id;

    @Column(name="name")
    private String name;

    @Column(name="category")
    private String category;

    @Column(name="price")
    private Double price;

    @Column(name="popularity_score")
    private Integer popularityScore;
}
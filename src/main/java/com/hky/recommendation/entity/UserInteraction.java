package com.hky.recommendation.entity;

import jakarta.persistence.*;

import lombok.Data;


@Entity
@Table(name="user_interaction")
@Data
public class UserInteraction {

    @Id
    @GeneratedValue
    @Column(name="id")
    private Long id;
    @Column(name="user_id")
    private Long userId;

    @Column(name="product_id")
    private Long productId;

    @Column(name="interaction_type")
    private String interactionType; // VIEW, CART, PURCHASE

}
package com.hky.recommendation.service;

import com.hky.recommendation.entity.Product;

import java.util.List;

public interface RecommendationService {
    public List<Product> getRecommendations(Long userId);
}

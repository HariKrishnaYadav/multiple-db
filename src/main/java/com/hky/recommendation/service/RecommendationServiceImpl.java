package com.hky.recommendation.service;

import com.hky.recommendation.entity.Product;
import com.hky.recommendation.entity.UserInteraction;
import com.hky.recommendation.product.repository.ProductRepository;
import com.hky.recommendation.UserInteraction.repository.UserInteractionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
@Slf4j
public class RecommendationServiceImpl implements RecommendationService{

    private final ProductRepository productRepository;

    private final UserInteractionRepository interactionRepository;

    public List<Product> getRecommendations(Long userId) {

        List<UserInteraction> interactions = interactionRepository.findByUserId(userId);

        if (interactions.isEmpty()) {
            return productRepository.findTrendingProducts();
        }

        Set<String> categories = interactions.stream()
                .map(i -> productRepository
                        .findById(i.getProductId())
                        .get()
                        .getCategory()
                )
                .collect(Collectors.toSet());

        return categories.stream().flatMap(category -> productRepository.findByCategory(category).stream())
                .distinct()
                .limit(10)
                .toList();
    }

}
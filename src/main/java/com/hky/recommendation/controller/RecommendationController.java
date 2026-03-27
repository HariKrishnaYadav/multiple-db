package com.hky.recommendation.controller;

import com.hky.recommendation.entity.Product;
import com.hky.recommendation.service.RecommendationServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/recommendations")
@RequiredArgsConstructor
public class RecommendationController {

    private final RecommendationServiceImpl service;

    @GetMapping("/{userId}")
    public List<Product> getRecommendations(
            @PathVariable Long userId){

        return service.getRecommendations(userId);

    }

}
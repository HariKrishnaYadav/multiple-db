package com.hky.recommendation.UserInteraction.repository;

import com.hky.recommendation.entity.UserInteraction;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public interface UserInteractionRepository
extends JpaRepository<UserInteraction, Long> {

    List<UserInteraction> findByUserId(Long userId);

}
package com.example.restaurant.repository;

import com.example.restaurant.entity.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    // Optional: get feedback by user
    List<Feedback> findByUserId(Long userId);
}


package com.example.restaurant.controller;

import com.example.restaurant.entity.Feedback;
import com.example.restaurant.entity.User;
import com.example.restaurant.repository.UserRepository;
import com.example.restaurant.service.FeedbackService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/feedback")
public class FeedbackController {

    private static final Logger log = LoggerFactory.getLogger(FeedbackController.class);

    @Autowired
    private FeedbackService feedbackService;

    @Autowired
    private UserRepository userRepository;

    // Get all feedback
    @GetMapping
    public List<Feedback> getAllFeedback() {
        log.info("Fetching all feedback entries");
        return feedbackService.getAllFeedback();
    }

    // Get feedback by ID
    @GetMapping("/{id}")
    public Feedback getFeedbackById(@PathVariable Long id) {
        log.info("Fetching feedback with ID: {}", id);
        return feedbackService.getFeedbackById(id);
    }

    // Create new feedback
    @PostMapping
    public Feedback createFeedback(@RequestBody Feedback feedback) {
        log.info("Creating new feedback for user ID: {}", feedback.getUser().getId());
        User user = userRepository.findById(feedback.getUser().getId())
                .orElseThrow(() -> {
                    log.error("User not found with ID: {}", feedback.getUser().getId());
                    return new RuntimeException("User not found");
                });
        feedback.setUser(user);
        feedback.setCreatedAt(LocalDateTime.now());
        Feedback saved = feedbackService.saveFeedback(feedback);
        log.info("Feedback created successfully with ID: {}", saved.getId());
        return saved;
    }

    // Update feedback
    @PutMapping("/{id}")
    public Feedback updateFeedback(@PathVariable Long id, @RequestBody Feedback feedback) {
        log.info("Updating feedback with ID: {}", id);
        Feedback existing = feedbackService.getFeedbackById(id);
        if (existing != null) {
            User user = userRepository.findById(feedback.getUser().getId())
                    .orElseThrow(() -> {
                        log.error("User not found with ID: {}", feedback.getUser().getId());
                        return new RuntimeException("User not found");
                    });
            existing.setUser(user);
            existing.setComment(feedback.getComment());
            existing.setRating(feedback.getRating());
            Feedback updated = feedbackService.saveFeedback(existing);
            log.info("Feedback updated successfully with ID: {}", updated.getId());
            return updated;
        }
        log.warn("Feedback with ID: {} not found for update", id);
        return null;
    }

    // Delete feedback
    @DeleteMapping("/{id}")
    public void deleteFeedback(@PathVariable Long id) {
        log.info("Deleting feedback with ID: {}", id);
        feedbackService.deleteFeedback(id);
        log.info("Feedback with ID: {} deleted successfully", id);
    }

    // Optional: Get feedback by user
    @GetMapping("/by-user/{userId}")
    public List<Feedback> getFeedbackByUser(@PathVariable Long userId) {
        log.info("Fetching feedback for user ID: {}", userId);
        return feedbackService.getFeedbackByUserId(userId);
    }
}

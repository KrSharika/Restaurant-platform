package com.example.restaurant.service;

import com.example.restaurant.entity.Feedback;
import com.example.restaurant.repository.FeedbackRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedbackService {

    private static final Logger logger = LoggerFactory.getLogger(FeedbackService.class);

    private final FeedbackRepository feedbackRepository;

    public FeedbackService(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    // Get all feedback
    public List<Feedback> getAllFeedback() {
        logger.info("Fetching all feedback entries");
        return feedbackRepository.findAll();
    }

    // Get feedback by ID
    public Feedback getFeedbackById(Long id) {
        logger.info("Fetching feedback with id={}", id);
        return feedbackRepository.findById(id).orElse(null);
    }

    // Save or update feedback
    public Feedback saveFeedback(Feedback feedback) {
        if (feedback.getId() == null) {
            logger.info("Saving new feedback from userId={}", feedback.getUser().getId());
        } else {
            logger.info("Updating feedback with id={} from userId={}", feedback.getId(), feedback.getUser().getId());
        }
        return feedbackRepository.save(feedback);
    }

    // Delete feedback
    public void deleteFeedback(Long id) {
        logger.warn("Deleting feedback with id={}", id);
        feedbackRepository.deleteById(id);
    }

    // Get feedback by user
    public List<Feedback> getFeedbackByUserId(Long userId) {
        logger.info("Fetching feedback entries for userId={}", userId);
        return feedbackRepository.findByUserId(userId);
    }
}

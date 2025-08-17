package com.example.restaurant.service;

import com.example.restaurant.entity.PaymentTransaction;
import com.example.restaurant.repository.PaymentTransactionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentTransactionService {

    private static final Logger logger = LoggerFactory.getLogger(PaymentTransactionService.class);

    private final PaymentTransactionRepository repository;

    public PaymentTransactionService(PaymentTransactionRepository repository) {
        this.repository = repository;
    }

    // ✅ Get all payments
    public List<PaymentTransaction> getAllPayments() {
        logger.info("Fetching all payment transactions");
        List<PaymentTransaction> payments = repository.findAll();
        logger.debug("Fetched {} payment transactions", payments.size());
        return payments;
    }

    // ✅ Get by ID
    public PaymentTransaction getPaymentById(Long id) {
        logger.info("Fetching payment transaction with id={}", id);

        return repository.findById(id).orElseThrow(() -> {
            logger.error("Payment transaction not found with id={}", id);
            return new RuntimeException("Payment not found with id: " + id);
        });
    }

    // ✅ Save or update payment
    public PaymentTransaction savePayment(PaymentTransaction paymentTransaction) {
        logger.info("Saving payment transaction (id={}, provider={}, status={})",
                paymentTransaction.getId(),
                paymentTransaction.getProvider(),
                paymentTransaction.getStatus());

        PaymentTransaction saved = repository.save(paymentTransaction);

        logger.info("Payment transaction saved successfully with id={}", saved.getId());
        logger.debug("Saved payment transaction details: {}", saved);

        return saved;
    }

    // ✅ Delete payment
    public void deletePayment(Long id) {
        logger.warn("Attempting to delete payment transaction with id={}", id);

        if (!repository.existsById(id)) {
            logger.error("Payment transaction not found with id={}", id);
            throw new RuntimeException("Payment not found with id: " + id);
        }

        repository.deleteById(id);
        logger.info("Payment transaction with id={} deleted successfully", id);
    }
}

package com.example.restaurant.controller;

import com.example.restaurant.entity.PaymentTransaction;
import com.example.restaurant.service.PaymentTransactionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private static final Logger log = LoggerFactory.getLogger(PaymentController.class);

    private final PaymentTransactionService paymentService;

    public PaymentController(PaymentTransactionService paymentService) {
        this.paymentService = paymentService;
    }

    // ✅ Create
    @PostMapping
    public ResponseEntity<PaymentTransaction> createPayment(@RequestBody PaymentTransaction payment) {
        log.info("Creating new payment transaction with amount: {} and provider: {}", 
                 payment.getAmount(), payment.getProvider());
        PaymentTransaction created = paymentService.savePayment(payment);
        log.info("Payment transaction created successfully with ID: {}", created.getId());
        return ResponseEntity.ok(created);
    }

    // ✅ Get all
    @GetMapping
    public ResponseEntity<List<PaymentTransaction>> getAllPayments() {
        log.info("Fetching all payment transactions");
        List<PaymentTransaction> payments = paymentService.getAllPayments();
        log.info("Fetched {} payment transactions", payments.size());
        return ResponseEntity.ok(payments);
    }

    // ✅ Get by id
    @GetMapping("/{id}")
    public ResponseEntity<PaymentTransaction> getPayment(@PathVariable Long id) {
        log.info("Fetching payment transaction with ID: {}", id);
        PaymentTransaction payment = paymentService.getPaymentById(id);
        log.info("Payment transaction found: ID={} Amount={} Status={}", 
                 payment.getId(), payment.getAmount(), payment.getStatus());
        return ResponseEntity.ok(payment);
    }

    // ✅ Update
    @PutMapping("/{id}")
    public ResponseEntity<PaymentTransaction> updatePayment(@PathVariable Long id, @RequestBody PaymentTransaction payment) {
        log.info("Updating payment transaction with ID: {}", id);
        PaymentTransaction existing = paymentService.getPaymentById(id);
        existing.setPaymentId(payment.getPaymentId());
        existing.setAmount(payment.getAmount());
        existing.setStatus(payment.getStatus());
        existing.setProvider(payment.getProvider());
        existing.setTimestamp(payment.getTimestamp() != null ? payment.getTimestamp() : existing.getTimestamp());
        PaymentTransaction updated = paymentService.savePayment(existing);
        log.info("Payment transaction with ID: {} updated successfully", updated.getId());
        return ResponseEntity.ok(updated);
    }

    // ✅ Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePayment(@PathVariable Long id) {
        log.info("Deleting payment transaction with ID: {}", id);
        paymentService.deletePayment(id);
        log.info("Payment transaction with ID: {} deleted successfully", id);
        return ResponseEntity.noContent().build();
    }
}

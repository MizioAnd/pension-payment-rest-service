package com.example.restservice;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

/**
 * In-memory store of processed pension payments, keyed by transaction ID.
 * Data is lost on restart.
 */
@Service
public class PensionPaymentService {

    private final Map<UUID, PensionPaymentResponse> payments = new ConcurrentHashMap<>();

    public PensionPaymentResponse save(PensionPaymentResponse payment) {
        payments.put(payment.transactionId(), payment);
        return payment;
    }

    public Optional<PensionPaymentResponse> findById(UUID transactionId) {
        return Optional.ofNullable(payments.get(transactionId));
    }
}

package com.example.restservice.ai;

import java.util.UUID;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import com.example.restservice.PensionPaymentService;

/**
 * Read-only operations the pension assistant may call. Never expose operations
 * that move money here.
 */
@Component
public class PensionTools {

    private final PensionPaymentService paymentService;

    public PensionTools(PensionPaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @Tool(description = "Look up a pension payment by its transaction ID and return its details")
    public String getPaymentById(
            @ToolParam(description = "The transaction ID, a UUID") String transactionId) {
        try {
            return paymentService.findById(UUID.fromString(transactionId))
                    .map(Object::toString)
                    .orElse("No payment found with transaction ID " + transactionId);
        } catch (IllegalArgumentException e) {
            return "Invalid transaction ID format: " + transactionId;
        }
    }
}

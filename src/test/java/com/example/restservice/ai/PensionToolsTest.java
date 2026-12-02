package com.example.restservice.ai;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import com.example.restservice.PensionPaymentResponse;
import com.example.restservice.PensionPaymentService;

class PensionToolsTest {

    private final PensionPaymentService service = new PensionPaymentService();
    private final PensionTools tools = new PensionTools(service);

    @Test
    void getPaymentById_existingPayment_returnsDetails() {
        var id = UUID.randomUUID();
        service.save(new PensionPaymentResponse(1, 2, 100, id));

        assertThat(tools.getPaymentById(id.toString())).contains(id.toString());
    }

    @Test
    void getPaymentById_unknownId_returnsNotFoundMessage() {
        assertThat(tools.getPaymentById(UUID.randomUUID().toString())).startsWith("No payment found");
    }

    @Test
    void getPaymentById_invalidId_returnsFormatMessage() {
        assertThat(tools.getPaymentById("abc")).startsWith("Invalid transaction ID format");
    }
}

package com.example.restservice;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import jakarta.validation.Valid;

@RestController
public class PensionPaymentController {
    // TODO: response object
    // Goal: move pension payment from one fund to another and to that as an idempotent operatio
    // ensure payment details are accompanied by an Id either linux time or something else to avoid double payment
    // 
    
    private static final String template = "Hello, %s!";
    private final AtomicLong counter = new AtomicLong();
    private final PensionPaymentService paymentService;

    public PensionPaymentController(PensionPaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/pensionpayment")
    public ResponseEntity<PensionPaymentResponse> PensionPayment(@Valid @RequestBody PensionPaymentRequest pensionPaymentRequest){
        // Debug: Assume payment fails
        // TODO: validations?
        // TODO: should it retry if failing status
        // TODO: 

        UUID transactionId;
        if (pensionPaymentRequest.transactionId() == null) {
            transactionId = UUID.randomUUID();
        }
        else{
            transactionId = pensionPaymentRequest.transactionId();
        }

        var result = paymentService.save(new PensionPaymentResponse(pensionPaymentRequest.accountIdSource(), pensionPaymentRequest.accountIdTarget(), pensionPaymentRequest.amount(), transactionId));
        var location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{Id}").buildAndExpand(transactionId).toUri();
        return ResponseEntity.created(location).body(result);
    }
}
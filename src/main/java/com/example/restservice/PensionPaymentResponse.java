package com.example.restservice;

import java.util.UUID;

public record PensionPaymentResponse (long accountIdSource, long accountIdTarget, double amount, UUID transactionId) { }

package com.example.restservice;

import java.util.UUID;

public record PensionPaymentRequest (long accountIdSource, long accountIdTarget, double amount, UUID transactionId) { }

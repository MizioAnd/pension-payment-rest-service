package com.example.restservice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClient;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class RestServiceApplicationTests {
	private final RestClient client;

	@Autowired 
	public RestServiceApplicationTests(RestClient pensionPaymentsClient){
		this.client = pensionPaymentsClient;
	}

	@Test
	void PensionPayment_TransferFunds_Success() {
		var requestBody = new PensionPaymentRequest(1, 2, 100, null);
		ResponseEntity<PensionPaymentResponse> response = client.post()
						.uri("/pensionpayment")
						.contentType(MediaType.APPLICATION_JSON)
						.body(requestBody)
						.retrieve()
						.toEntity(PensionPaymentResponse.class);
		
		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
		assertThat(response.getBody().transactionId()).isNotNull();
	}
}

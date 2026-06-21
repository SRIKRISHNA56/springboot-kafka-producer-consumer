package com.event.driven.systeam.implementation;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import com.event.driven.systeam.model.CreatProductRequest;
import com.event.driven.systeam.service.ProductCreatedEvent;
import com.event.driven.systeam.service.ProductService;

@Service
public class ServiceImpl implements ProductService {
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	KafkaTemplate<String, ProductCreatedEvent> kakaTemplate;

	public ServiceImpl(KafkaTemplate<String, ProductCreatedEvent> kakaTemplate) {
		super();
		this.kakaTemplate = kakaTemplate;
	}

	@Override
	public String creatProducts(CreatProductRequest creatProductRequest) {
		String productId = UUID.randomUUID().toString();
		ProductCreatedEvent productCreatedEvent = new ProductCreatedEvent(productId, creatProductRequest.getQuantity(),
				creatProductRequest.getPrice(), creatProductRequest.getTitile());
		CompletableFuture<SendResult<String, ProductCreatedEvent>> future = kakaTemplate
				.send("product-created-events-topic", productId, productCreatedEvent);
		future.whenComplete((result, exception) -> {
			if (exception != null) {
				logger.error("fail to sent the message : " + exception.getMessage());
			} else {
				logger.info("message sent sucessfully" + result.getRecordMetadata());
			}
		});
		logger.error("******** return of productId");
		return productId;
	}
}

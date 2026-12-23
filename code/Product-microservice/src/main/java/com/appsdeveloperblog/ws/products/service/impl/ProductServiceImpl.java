package com.appsdeveloperblog.ws.products.service.impl;

import com.appsdeveloperblog.ws.core.ProductCreatedEvent;
import com.appsdeveloperblog.ws.products.model.CreateProductRestModel;
import com.appsdeveloperblog.ws.products.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.ExecutionException;

@Service
public class ProductServiceImpl implements ProductService {
    private final KafkaTemplate<String, ProductCreatedEvent> kafkaTemplate;
    private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());

    public ProductServiceImpl(KafkaTemplate<String, ProductCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

//    /**
//     * This is asynchronous way to send an event, here we are not waiting for the response
//     * from the Kafka queues
//     * @param product
//     * @return
//     */
//    @Override
//    public String createProduct(CreateProductRestModel product) {
//        String productId = UUID.randomUUID().toString();
//
//        ProductCreatedEvent productCreatedEvent =
//                new ProductCreatedEvent(productId, product.getTitle(), product.getPrice(), product.getQuantity());
//
//        CompletableFuture<SendResult<String, ProductCreatedEvent>> future =
//                kafkaTemplate.send("product-created-events-topic", productId, productCreatedEvent);
//
//        future.whenComplete((result, exception) -> {
//            if(exception != null) {
//                LOGGER.error("*******Failed to sent message : " +  exception.getMessage());
//            } else {
//                LOGGER.info("*******Successfully sent product :" + result.getRecordMetadata());
//            }
//        });
//
//        LOGGER.info("***** Returning product id *****");
//
//        return productId;
//    }

    @Override
    public String createProduct(CreateProductRestModel product) throws ExecutionException, InterruptedException {
        String productId = UUID.randomUUID().toString();

        ProductCreatedEvent productCreatedEvent =
                new ProductCreatedEvent(productId, product.getTitle(), product.getPrice(), product.getQuantity());

        LOGGER.info("***** Publishing product *****");


        SendResult<String, ProductCreatedEvent> result =
                kafkaTemplate.send("product-created-events-topic", productId, productCreatedEvent)
                .get();

        LOGGER.info("Partition : " + result.getRecordMetadata().partition());
        LOGGER.info("Topic name : " + result.getRecordMetadata().topic());
        LOGGER.info("Topic name : " + result.getRecordMetadata().offset());

        LOGGER.info("***** Returning product id *****");

        return productId;
    }
}

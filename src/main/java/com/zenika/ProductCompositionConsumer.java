package com.zenika;

import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.smallrye.reactive.messaging.kafka.Record;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProductCompositionConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(ProductCompositionConsumer.class);

    @Incoming("product-compositions")
    public void consumeProductComposition(Record<String, ProductComposition> record) {
        LOGGER.info("Received message");
        LOGGER.info(record.key());
        if (record.value().materials() != null) {
            LOGGER.info(record.value().materials().get(0).id());
            LOGGER.info(record.value().materials().get(0).weightInGram().toString());
        }
    }
}

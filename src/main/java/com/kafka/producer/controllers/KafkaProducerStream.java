package com.kafka.producer.controllers;

import com.kafka.producer.dto.LocationDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;

import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.function.Supplier;

@Slf4j
@Configuration
public class KafkaProducerStream {

    @Bean
    public Supplier<Message<LocationDTO>> getLocationDTO() {

        Random random = new Random();

        return () -> {

            String riderId =
                    "rider-" + random.nextInt(20);

            LocationDTO locationDTO =
                    new LocationDTO(riderId, 12.34, 56.78);

            log.info("Sending message to Kafka: {}", locationDTO);

            return MessageBuilder
                    .withPayload(locationDTO)
                    .setHeader(KafkaHeaders.KEY, riderId)
                    .build();
        };
    }

    @Bean
    public Supplier<Message<String>> getStatus() {

        Random random = new Random();

        return () -> {

            String riderId =
                    "rider-" + random.nextInt(20);
            String status = random.nextBoolean() ? "ON_ROUTE" : "OFF_ROUTE";

            log.info("Sending staus to Kafka: {}", status);

            return MessageBuilder
                    .withPayload("Rider id: " + riderId + " Status: " + status )
                    .setHeader(KafkaHeaders.KEY, riderId)
                    .setHeader(MessageHeaders.CONTENT_TYPE, "text/plain")
                    .build();
        };
    }

}

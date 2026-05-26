//package com.kafka.producer.controllers;
//
//import com.kafka.producer.dto.LocationDTO;
//import org.springframework.kafka.core.KafkaTemplate;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//public class KafkaProducer {
//    private final KafkaTemplate<String, LocationDTO> kafkaTemplate;
//
//    public KafkaProducer(KafkaTemplate<String, LocationDTO> kafkaTemplate) {
//        this.kafkaTemplate = kafkaTemplate;
//    }
//
//    @PostMapping("/send")
//    public String send(@RequestParam String message) {
//        LocationDTO locationDTO = new LocationDTO("123", 12.34, 56.78);
//        kafkaTemplate.send("my-topic-new-from-java", locationDTO);
//        return "Message sent to Kafka: " + locationDTO.getRiderId();
//    }
//}

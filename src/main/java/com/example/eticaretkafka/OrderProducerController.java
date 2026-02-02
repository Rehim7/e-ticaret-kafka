package com.example.eticaretkafka;

import com.example.eticaretkafka.dto.OrderDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/kafka")
public class OrderProducerController {
    private final KafkaTemplate<String, Object> kafkaTemplate;
    public OrderProducerController(KafkaTemplate<String, Object> kafkaTemplate) {

        this.kafkaTemplate = kafkaTemplate;
    }

    @Value("${app.kafka.topic}")
    private String topic;

    @PostMapping("/send")
    public String sendMessage(@RequestParam Long orderId
    ,@RequestParam Double amount
    ,@RequestParam String status) {
        try {
            OrderDto orderDto = new OrderDto(orderId, amount, status);
            kafkaTemplate.send(topic, orderDto);
            return "OK" + orderDto;
        } catch (Exception e) {
            return "ERROR" + e.getMessage();
        }
    }


}

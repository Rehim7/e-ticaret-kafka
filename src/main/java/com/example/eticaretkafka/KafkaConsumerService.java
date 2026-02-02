package com.example.eticaretkafka;

import com.example.eticaretkafka.dto.OrderDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {
    private static final Logger logger = LoggerFactory.getLogger(KafkaConsumerService.class);


    @KafkaListener(topics = "${app.kafka.topic}", groupId = "my-group")
    public void listen(OrderDto orderDto) {
        logger.info("Received OrderDto: {}", orderDto);
    }
}

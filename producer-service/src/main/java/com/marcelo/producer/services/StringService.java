package com.marcelo.producer.services;

import com.marcelo.producer.configs.RabbiMQConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import static com.marcelo.producer.configs.RabbiMQConfig.ENG_NAME_MARKETPLACE;
import static com.marcelo.producer.configs.RabbiMQConfig.RK_PRODUCT_LOG;

@Log4j2
@Service
@RequiredArgsConstructor
public class StringService {
    private final RabbitTemplate rabbitTemplate;

    public void produce(String message){
        log.info("Received message {}", message);
        rabbitTemplate.convertAndSend(ENG_NAME_MARKETPLACE, RK_PRODUCT_LOG, message);
    }
}

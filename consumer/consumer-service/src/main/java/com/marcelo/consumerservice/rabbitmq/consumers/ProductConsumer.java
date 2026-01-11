package com.marcelo.consumerservice.rabbitmq.consumers;

import constantes.RabbitMQConstants;
import dtos.ProductDTO;
import lombok.extern.log4j.Log4j2;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Log4j2
@Component
public class ProductConsumer {

    @RabbitListener(queues = {RabbitMQConstants.RK_PRODUCT_LOG})
    public void consumerLog(ProductDTO message){
        log.info("Received a message: {}", message.toString());
    }
}

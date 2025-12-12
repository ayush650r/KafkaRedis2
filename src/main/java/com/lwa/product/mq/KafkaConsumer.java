package com.lwa.product.mq;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Configuration
public class KafkaConsumer {

    @KafkaListener(topics = "Order-update-topic",groupId = "group-1")
    public void recieveItemToOrder(String item)
    {
        System.out.println(item);
    }
}

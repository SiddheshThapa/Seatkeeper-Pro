package com.seatkeeper.service;


import com.seatkeeper.config.RabbitConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;


@Service
public class MessagingService {
    private final RabbitTemplate rabbitTemplate;
    public MessagingService(RabbitTemplate rabbitTemplate) { this.rabbitTemplate = rabbitTemplate; }
    public void emitConfirmed(Long eventId, String seatKey, String userId) {
        String payload = "CONFIRMED|" + eventId + "|" + seatKey + "|" + userId;
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, "", payload);
    }
}
package com.seatkeeper.config;


import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class RabbitConfig {
    public static final String EXCHANGE = "reservation.events";
    public static final String QUEUE = "reservation.events.log";


    @Bean
    public Exchange reservationExchange() {
        return ExchangeBuilder.fanoutExchange(EXCHANGE).durable(true).build();
    }
    @Bean
    public Queue logQueue() {
        return QueueBuilder.durable(QUEUE).build();
    }
    @Bean
    public Binding binding() {
        return BindingBuilder.bind(logQueue()).to(reservationExchange()).with("").noargs();
    }
}
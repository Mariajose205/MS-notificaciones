package com.fitlife.notification.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    // Constantes para las colas, exchanges y routing keys
    public static final String NOTIFICATION_QUEUE = "notification.queue";
    public static final String RESERVATION_NOTIFICATION_QUEUE = "reservation.notification.queue";
    public static final String PAYMENT_NOTIFICATION_QUEUE = "payment.notification.queue";
    
    public static final String NOTIFICATION_EXCHANGE = "notification.exchange";
    public static final String RESERVATION_EXCHANGE = "reservation.exchange";
    public static final String PAYMENT_EXCHANGE = "payment.exchange";
    
    public static final String NOTIFICATION_ROUTING_KEY = "notification.created";
    public static final String RESERVATION_NOTIFICATION_ROUTING_KEY = "reservation.completed";
    public static final String PAYMENT_NOTIFICATION_ROUTING_KEY = "payment.completed";

    @Bean
    public Queue notificationQueue() {
        return QueueBuilder.durable(NOTIFICATION_QUEUE).build();
    }

    @Bean
    public Queue reservationNotificationQueue() {
        return QueueBuilder.durable(RESERVATION_NOTIFICATION_QUEUE).build();
    }

    @Bean
    public Queue paymentNotificationQueue() {
        return QueueBuilder.durable(PAYMENT_NOTIFICATION_QUEUE).build();
    }

    @Bean
    public TopicExchange notificationExchange() {
        return new TopicExchange(NOTIFICATION_EXCHANGE);
    }

    @Bean
    public TopicExchange reservationExchange() {
        return new TopicExchange(RESERVATION_EXCHANGE);
    }

    @Bean
    public TopicExchange paymentExchange() {
        return new TopicExchange(PAYMENT_EXCHANGE);
    }

    @Bean
    public Binding notificationQueueBinding() {
        return BindingBuilder
                .bind(notificationQueue())
                .to(notificationExchange())
                .with(NOTIFICATION_ROUTING_KEY);
    }

    @Bean
    public Binding reservationNotificationQueueBinding() {
        return BindingBuilder
                .bind(reservationNotificationQueue())
                .to(reservationExchange())
                .with(RESERVATION_NOTIFICATION_ROUTING_KEY);
    }

    @Bean
    public Binding paymentNotificationQueueBinding() {
        return BindingBuilder
                .bind(paymentNotificationQueue())
                .to(paymentExchange())
                .with(PAYMENT_NOTIFICATION_ROUTING_KEY);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(jsonMessageConverter());
        return rabbitTemplate;
    }
}

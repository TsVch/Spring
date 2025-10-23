package org.example.config;

import jakarta.jms.Queue;
import org.apache.activemq.artemis.jms.client.ActiveMQQueue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Конфигурация JMS-компонентов.
 * Брокер Artemis поднимается автоматически (spring.artemis.mode=embedded).
 */
@Configuration
public class ActiveMQConfig {

    /**
     * Регистрируем очередь, которую будут использовать продюсер и консюмер.
     */
    @Bean
    public Queue messageQueue() {
        return new ActiveMQQueue("db.queue");
    }
}

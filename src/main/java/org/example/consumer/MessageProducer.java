package org.example.consumer;

import jakarta.jms.Queue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class MessageProducer {

    private final JmsTemplate jmsTemplate;
    private final Queue queue;

    @Autowired
    public MessageProducer(JmsTemplate jmsTemplate, Queue queue) {
        this.jmsTemplate = jmsTemplate;
        this.queue = queue;
    }

    @Scheduled(fixedRate = 3000)
    public void send() {
        String msg = "Message-" + UUID.randomUUID();
        System.out.println("📤 Отправка: " + msg);
        jmsTemplate.convertAndSend(queue, msg);
    }
}


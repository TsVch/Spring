package org.example.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class MessageConsumer {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public MessageConsumer(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @JmsListener(destination = "db.queue")
    public void receiveMessage(String message) {
        System.out.println("📩 Получено: " + message);

        // 1. Вставляем сообщение
        jdbcTemplate.update("INSERT INTO messages(body) VALUES (?)", message);

        // 2. Получаем ID последней записи
        Long messageId = jdbcTemplate.queryForObject("SELECT MAX(id) FROM messages", Long.class);

        // 3. Вставляем заголовки (пример)
        jdbcTemplate.update("INSERT INTO headers(message_id, header_key, header_value) VALUES (?, ?, ?)",
                messageId, "uuid", UUID.randomUUID().toString());

        jdbcTemplate.update("INSERT INTO headers(message_id, header_key, header_value) VALUES (?, ?, ?)",
                messageId, "timestamp", String.valueOf(System.currentTimeMillis()));

        System.out.println("💾 Записано сообщение в БД, id=" + messageId);
    }
}


package org.example.model;

import jakarta.persistence.*;

@Entity
@Table(name = "headers")
public class MessageHeader {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "header_key")
    private String key;

    @Column(name = "header_value")
    private String value;

    // Связь с MessageEntity
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "message_id")
    private MessageEntity message;

    public MessageHeader() {}

    public MessageHeader(String key, String value, MessageEntity message) {
        this.key = key;
        this.value = value;
        this.message = message;
    }

    // --- Getters/Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }

    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }

    public MessageEntity getMessage() { return message; }
    public void setMessage(MessageEntity message) { this.message = message; }
}

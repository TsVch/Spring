package org.example.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "messages")
public class MessageEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "body", nullable = false)
    private String body;

    // Связь с таблицей заголовков (один message -> много headers)
    @OneToMany(mappedBy = "message", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<MessageHeader> headers;

    public MessageEntity() {}

    public MessageEntity(String body) {
        this.body = body;
    }

    // --- Getters/Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }

    public List<MessageHeader> getHeaders() { return headers; }
    public void setHeaders(List<MessageHeader> headers) { this.headers = headers; }
}


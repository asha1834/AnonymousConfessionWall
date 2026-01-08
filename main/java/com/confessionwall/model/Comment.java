package com.confessionwall.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "comment")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 1000)
    private String content;

    @Column(nullable = false)
    private String status = "PENDING";

    @ManyToOne
    @JoinColumn(name = "confession_id", nullable = false)
    @JsonIgnoreProperties("confession")
    private Confession confession;

    private LocalDateTime createdAt = LocalDateTime.now();

    // 🔹 Constructors
    public Comment() {}

    public Comment(String content, Confession confession) {
        this.content = content;
        this.confession = confession;
    }

    // 🔹 Getters & Setters
    public Long getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Confession getConfession() {
        return confession;
    }

    public void setConfession(Confession confession) {
        this.confession = confession;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}

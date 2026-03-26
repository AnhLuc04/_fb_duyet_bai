package com.example.cms.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String content;

    private String mediaUrl;
    private String mediaType; // IMAGE or VIDEO
    private String status = "PENDING";
    private Long authorId;
    private LocalDateTime createdAt = LocalDateTime.now();
}
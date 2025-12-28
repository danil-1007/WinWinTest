package com.example.auth.model;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="process_log")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProcessLog {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
    private UUID id;

    private String input;
    private String output;
    private Instant createdAt = Instant.now();
    private String userId;

    
}
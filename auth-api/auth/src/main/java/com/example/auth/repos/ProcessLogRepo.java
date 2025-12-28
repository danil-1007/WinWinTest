package com.example.auth.repos;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.auth.model.ProcessLog;

public interface ProcessLogRepo extends JpaRepository<ProcessLog, UUID> {

}

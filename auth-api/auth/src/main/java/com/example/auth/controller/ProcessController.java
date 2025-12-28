package com.example.auth.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.auth.dto.TransformResponse;
import com.example.auth.model.ProcessLog;
import com.example.auth.repos.ProcessLogRepo;
import com.example.auth.services.DataApiClient;


@RestController
@RequestMapping("/api")
public class ProcessController {
  private final ProcessLogRepo processLogRepo;
    
  private final DataApiClient dataApiClient;

    public ProcessController(DataApiClient dataApiClient, ProcessLogRepo processLogRepo) {
        this.processLogRepo = processLogRepo;
        this.dataApiClient = dataApiClient;
    }

    @PostMapping("/process")
    public ResponseEntity<?> process(@RequestBody Map<String, String> req,
                                     Authentication auth) {

        String userId = auth.getName();
        String text = req.get("text");

        TransformResponse result =
                dataApiClient.transform(text);
        
        ProcessLog log = new ProcessLog();
        log.setInput(text);
        log.setOutput(result.getResult());
        log.setUserId(userId);

        processLogRepo.save(log);

        return ResponseEntity.ok(result);
    }
    
}

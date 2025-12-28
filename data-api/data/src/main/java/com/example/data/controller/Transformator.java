package com.example.data.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.data.dto.TransformRequest;
import com.example.data.dto.TransformResponse;

@RestController
@RequestMapping("api")
public class Transformator {
    @Value("${internal.token}")
    private String internalToken;

    @PostMapping("/transform")
    public ResponseEntity<?> transform(
            @RequestHeader("X-Internal-Token") String token,
            @RequestBody TransformRequest request
    ) {
        if (!internalToken.equals(token)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        String result = new StringBuilder(request.getText())
                .reverse()
                .toString()
                .toUpperCase();

        return ResponseEntity.ok(new TransformResponse(result));
    }
    
}

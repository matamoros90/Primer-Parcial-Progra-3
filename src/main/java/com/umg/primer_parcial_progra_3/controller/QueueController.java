package com.umg.primer_parcial_progra_3.controller;

import com.umg.primer_parcial_progra_3.model.QueueItem;
import com.umg.primer_parcial_progra_3.service.QueueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/queue")
public class QueueController {

    private final QueueService service;

    public QueueController(QueueService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> enqueue(@RequestBody QueueItem item) {
        try {
            QueueItem createdItem = service.enqueue(item);
            return new ResponseEntity<>(createdItem, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return buildErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/front")
    public ResponseEntity<?> front() {
        try {
            QueueItem item = service.front();
            return ResponseEntity.ok(item);
        } catch (IllegalStateException e) {
            return buildErrorResponse(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping
    public ResponseEntity<?> dequeue() {
        try {
            service.dequeue();
            return ResponseEntity.noContent().build();
        } catch (IllegalStateException e) {
            return buildErrorResponse(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping
    public ResponseEntity<List<QueueItem>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    private ResponseEntity<Map<String, String>> buildErrorResponse(String message, HttpStatus status) {
        Map<String, String> response = new HashMap<>();
        response.put("error", message);
        return ResponseEntity.status(status).body(response);
    }
}

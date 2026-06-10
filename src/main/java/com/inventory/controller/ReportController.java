package com.inventory.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "*", maxAge = 3600)
public class ReportController {

    @GetMapping("/sales")
    public ResponseEntity<?> getSalesReport() {
        return ResponseEntity.ok().body(new Object());
    }

    @GetMapping("/inventory")
    public ResponseEntity<?> getInventoryReport() {
        return ResponseEntity.ok().body(new Object());
    }

    @GetMapping("/revenue")
    public ResponseEntity<?> getRevenueReport() {
        return ResponseEntity.ok().body(new Object());
    }
}

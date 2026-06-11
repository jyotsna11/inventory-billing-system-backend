package com.inventory.controller;

import com.inventory.dto.InvoiceDTO;
import com.inventory.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/invoices")
@CrossOrigin(origins = "*")
public class InvoiceController {
    @Autowired
    private InvoiceService invoiceService;

    @PostMapping("/generate")
    public ResponseEntity<InvoiceDTO> generateInvoice(@RequestParam Long orderId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(invoiceService.generateInvoice(orderId));
    }

    @PostMapping("/{id}/payment")
    public ResponseEntity<InvoiceDTO> recordPayment(@PathVariable Long id, @RequestParam BigDecimal amount) {
        return ResponseEntity.ok(invoiceService.recordPayment(id, amount));
    }

    @GetMapping("/{id}")
    public ResponseEntity<InvoiceDTO> getInvoice(@PathVariable Long id) {
        return ResponseEntity.ok(invoiceService.getInvoice(id));
    }

    @GetMapping
    public ResponseEntity<List<InvoiceDTO>> getAllInvoices() {
        return ResponseEntity.ok(invoiceService.getAllInvoices());
    }

    @GetMapping("/pending")
    public ResponseEntity<List<InvoiceDTO>> getPendingInvoices() {
        return ResponseEntity.ok(invoiceService.getPendingInvoices());
    }
}
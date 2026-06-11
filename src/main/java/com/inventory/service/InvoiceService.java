package com.inventory.service;

import com.inventory.entity.Invoice;
import com.inventory.entity.Order;
import com.inventory.dto.InvoiceDTO;
import com.inventory.repository.InvoiceRepository;
import com.inventory.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@Service
public class InvoiceService {
    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private OrderRepository orderRepository;

    private static final BigDecimal TAX_RATE = BigDecimal.valueOf(0.18); // 18% GST
    private static final DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE_TIME;

    public InvoiceDTO generateInvoice(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        Invoice invoice = new Invoice();
        invoice.setInvoiceNumber("INV-" + UUID.randomUUID().toString().substring(0, 8));
        invoice.setOrder(order);
        invoice.setSubtotal(order.getTotalAmount());
        invoice.setTaxAmount(order.getTotalAmount().multiply(TAX_RATE));
        invoice.setTotalAmount(invoice.getSubtotal().add(invoice.getTaxAmount()));
        invoice.setPaymentStatus(Invoice.PaymentStatus.PENDING);
        invoice.setInvoiceDate(LocalDateTime.now());
        invoice.setDueDate(LocalDateTime.now().plusDays(30));

        invoice = invoiceRepository.save(invoice);
        return mapToDTO(invoice);
    }

    public InvoiceDTO recordPayment(Long invoiceId, BigDecimal amount) {
        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));

        if (invoice.getPaidAmount() == null) {
            invoice.setPaidAmount(BigDecimal.ZERO);
        }

        BigDecimal newPaidAmount = invoice.getPaidAmount().add(amount);
        invoice.setPaidAmount(newPaidAmount);

        if (newPaidAmount.compareTo(invoice.getTotalAmount()) >= 0) {
            invoice.setPaymentStatus(Invoice.PaymentStatus.PAID);
        }

        invoice = invoiceRepository.save(invoice);
        return mapToDTO(invoice);
    }

    public InvoiceDTO getInvoice(Long id) {
        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));
        return mapToDTO(invoice);
    }

    public List<InvoiceDTO> getAllInvoices() {
        return invoiceRepository.findAll().stream()
                .map(this::mapToDTO)
                .toList();
    }

    public List<InvoiceDTO> getPendingInvoices() {
        return invoiceRepository.findByPaymentStatus(Invoice.PaymentStatus.PENDING).stream()
                .map(this::mapToDTO)
                .toList();
    }

    private InvoiceDTO mapToDTO(Invoice invoice) {
        InvoiceDTO dto = new InvoiceDTO();
        dto.setId(invoice.getId());
        dto.setInvoiceNumber(invoice.getInvoiceNumber());
        dto.setOrderId(invoice.getOrder().getId());
        dto.setSubtotal(invoice.getSubtotal());
        dto.setTaxAmount(invoice.getTaxAmount());
        dto.setTotalAmount(invoice.getTotalAmount());
        dto.setPaidAmount(invoice.getPaidAmount());
        dto.setPaymentStatus(invoice.getPaymentStatus().toString());
        dto.setInvoiceDate(invoice.getInvoiceDate().format(formatter));
        dto.setDueDate(invoice.getDueDate().format(formatter));
        return dto;
    }
}
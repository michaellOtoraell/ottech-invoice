package com.otorael.ottech_invoice.controller;

import com.otorael.ottech_invoice.model.InvoiceRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/invoices")
public class InvoiceRestController {

    @PostMapping("/preview")
    public ResponseEntity<Map<String, Object>> previewInvoice(@RequestBody InvoiceRequest request) {

        double total = request.getPrices()
                .stream()
                .mapToDouble(Double::doubleValue)
                .sum();

        Map<String, Object> response = new HashMap<>();
        response.put("companyName", "OTTECH SOLUTIONS"); // predefined
        response.put("currency", request.getCurrency());
        response.put("paymentMethod", request.getPaymentMethods());
        response.put("particulars", request.getParticulars());
        response.put("prices", request.getPrices());
        response.put("total", total);

        return ResponseEntity.ok(response);
    }
}
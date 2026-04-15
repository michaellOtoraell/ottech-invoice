package com.otorael.ottech_invoice.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceRequest {

    // Line items
    private List<String> particulars;
    private List<Integer> quantities;
    private List<Double> prices;

    // Payment
    private List<String> paymentMethods;

    // Currency
    private String currency;

    // Invoice meta
    private String invoiceNumber;
    private String invoiceDate;
    private String dueDate;
    private String notes;

    // Sender / company (all optional)
    private String companyName;
    private String companyPhone;
    private String companyEmail;
    private String companyWebsite;
    private String companyAddress;
    private String companyTax;
    private String companyLogoBase64;

    // Client / bill-to (all optional)
    private String clientName;
    private String clientEmail;
    private String clientPhone;
    private String clientAddress;
}
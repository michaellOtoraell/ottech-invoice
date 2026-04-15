package com.otorael.ottech_invoice.service;

import com.otorael.ottech_invoice.model.InvoiceRequest;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class InvoiceService {

    private final TemplateEngine templateEngine;

    public InvoiceService(TemplateEngine templateEngine) {
        this.templateEngine = templateEngine;
    }

    public byte[] generateInvoice(InvoiceRequest request) throws Exception {

        List<String> particulars = request.getParticulars();
        List<Integer> quantities = request.getQuantities();
        List<Double> prices = request.getPrices();

        List<Double> lineTotals = new ArrayList<>();
        double grandTotal = 0;
        for (int i = 0; i < particulars.size(); i++) {
            int qty = (quantities != null && i < quantities.size()) ? quantities.get(i) : 1;
            double unitPrice = (prices != null && i < prices.size()) ? prices.get(i) : 0.0;
            double lineTotal = qty * unitPrice;
            lineTotals.add(lineTotal);
            grandTotal += lineTotal;
        }

        String companyName = (request.getCompanyName() != null && !request.getCompanyName().isBlank())
                ? request.getCompanyName() : "OTTECH SOLUTIONS";

        Context context = new Context();

        // Company
        context.setVariable("companyName", companyName);
        context.setVariable("companyPhone", request.getCompanyPhone());
        context.setVariable("companyEmail", request.getCompanyEmail());
        context.setVariable("companyWebsite", request.getCompanyWebsite());
        context.setVariable("companyAddress", request.getCompanyAddress());
        context.setVariable("companyTax", request.getCompanyTax());
        context.setVariable("companyLogoBase64", request.getCompanyLogoBase64());

        // Client
        context.setVariable("clientName", request.getClientName());
        context.setVariable("clientEmail", request.getClientEmail());
        context.setVariable("clientPhone", request.getClientPhone());
        context.setVariable("clientAddress", request.getClientAddress());

        // Invoice meta
        context.setVariable("invoiceNumber", request.getInvoiceNumber());
        context.setVariable("invoiceDate", request.getInvoiceDate());
        context.setVariable("dueDate", request.getDueDate());
        context.setVariable("notes", request.getNotes());

        // Items
        context.setVariable("particulars", particulars);
        context.setVariable("quantities", quantities != null ? quantities : List.of());
        context.setVariable("prices", prices);
        context.setVariable("lineTotals", lineTotals);
        context.setVariable("grandTotal", grandTotal);
        context.setVariable("currency", request.getCurrency());

        // Payment
        context.setVariable("paymentMethods", request.getPaymentMethods());

        String html = templateEngine.process("invoice", context);

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PdfRendererBuilder builder = new PdfRendererBuilder();
        builder.withHtmlContent(html, "classpath:/static/");
        builder.toStream(outputStream);
        builder.run();

        return outputStream.toByteArray();
    }
}
package com.zestrova.invoice.service;

import com.zestrova.invoice.dto.InvoiceResponse;

import java.util.UUID;

public interface InvoiceService {

    InvoiceResponse generateInvoice(UUID orderId);

    InvoiceResponse getInvoiceByOrderId(UUID orderId);

    InvoiceResponse getInvoiceById(UUID invoiceId);
}
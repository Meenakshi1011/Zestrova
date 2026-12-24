package com.zestrova.payment.service;

import com.zestrova.payment.dto.CreatePaymentRequest;
import com.zestrova.payment.dto.PaymentResponse;

import java.util.UUID;

public interface PaymentService {

    PaymentResponse createPayment(CreatePaymentRequest request);

    PaymentResponse getPaymentByOrderId(UUID orderId);

    PaymentResponse processPayment(UUID paymentId);

    PaymentResponse refundPayment(UUID paymentId);
}
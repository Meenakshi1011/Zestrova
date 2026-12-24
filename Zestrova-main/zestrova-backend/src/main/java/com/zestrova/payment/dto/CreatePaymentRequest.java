package com.zestrova.payment.dto;

import com.zestrova.payment.entity.PaymentMethod;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class CreatePaymentRequest {

    @NotNull(message = "Order is required")
    private UUID orderId;

    @NotNull(message = "Payment method is required")
    private PaymentMethod method;
}
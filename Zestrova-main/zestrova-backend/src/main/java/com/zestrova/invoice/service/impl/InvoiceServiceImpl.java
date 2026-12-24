package com.zestrova.invoice.service.impl;

import com.zestrova.invoice.dto.InvoiceItemResponse;
import com.zestrova.invoice.dto.InvoiceResponse;
import com.zestrova.invoice.entity.Invoice;
import com.zestrova.invoice.repository.InvoiceRepository;
import com.zestrova.invoice.service.InvoiceService;
import com.zestrova.order.entity.Order;
import com.zestrova.order.entity.OrderStatus;
import com.zestrova.order.repository.OrderRepository;
import com.zestrova.user.entity.User;
import com.zestrova.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public InvoiceResponse generateInvoice(UUID orderId) {

        Order order = getOrder(orderId);

        User user = getLoggedInUser();

        validateCustomerAccess(order, user);

        if (order.getStatus() != OrderStatus.DELIVERED) {
            throw new RuntimeException(
                    "Invoice can only be generated for delivered orders"
            );
        }

        Invoice existingInvoice = invoiceRepository
                .findByOrderId(orderId)
                .orElse(null);

        if (existingInvoice != null) {
            return mapToResponse(existingInvoice);
        }

        Invoice invoice = new Invoice();

        invoice.setOrder(order);
        invoice.setInvoiceNumber(
                generateInvoiceNumber()
        );

        invoice.setSubtotal(order.getSubtotal());
        invoice.setDeliveryFee(order.getDeliveryFee());
        invoice.setTax(order.getTax());
        invoice.setDiscount(order.getDiscount());
        invoice.setTotalAmount(order.getTotalAmount());

        return mapToResponse(
                invoiceRepository.save(invoice)
        );
    }

    @Override
    @Transactional(readOnly = true)
    public InvoiceResponse getInvoiceByOrderId(
            UUID orderId) {

        Invoice invoice = invoiceRepository
                .findByOrderId(orderId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Invoice not found"
                        ));

        User user = getLoggedInUser();

        validateCustomerAccess(
                invoice.getOrder(),
                user
        );

        return mapToResponse(invoice);
    }

    @Override
    @Transactional(readOnly = true)
    public InvoiceResponse getInvoiceById(
            UUID invoiceId) {

        Invoice invoice = invoiceRepository
                .findById(invoiceId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Invoice not found"
                        ));

        User user = getLoggedInUser();

        validateCustomerAccess(
                invoice.getOrder(),
                user
        );

        return mapToResponse(invoice);
    }

    private Order getOrder(UUID orderId) {

        return orderRepository
                .findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Order not found"
                        ));
    }

    private void validateCustomerAccess(
            Order order,
            User user) {

        if (!order.getCustomer()
                .getId()
                .equals(user.getId())) {

            throw new RuntimeException(
                    "You are not allowed to access this invoice"
            );
        }
    }

    private User getLoggedInUser() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        return userRepository
                .findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"
                        ));
    }

    private String generateInvoiceNumber() {

        return "QB-INV-" +
                System.currentTimeMillis();
    }

    private InvoiceResponse mapToResponse(
            Invoice invoice) {

        Order order = invoice.getOrder();

        List<InvoiceItemResponse> items =
                order.getItems()
                        .stream()
                        .map(item ->
                                new InvoiceItemResponse(
                                        item.getItemName(),
                                        item.getItemPrice(),
                                        item.getQuantity(),
                                        item.getSubtotal()
                                )
                        )
                        .toList();

        String customerName =
                order.getCustomer().getFirstName()
                        + " "
                        + order.getCustomer().getLastName();

        return new InvoiceResponse(
                invoice.getId(),
                invoice.getInvoiceNumber(),
                order.getId(),
                customerName,
                order.getCustomer().getEmail(),
                order.getRestaurant().getName(),
                order.getDeliveryAddress(),
                order.getDeliveryPhone(),
                invoice.getSubtotal(),
                invoice.getDeliveryFee(),
                invoice.getTax(),
                invoice.getDiscount(),
                invoice.getTotalAmount(),
                invoice.getCreatedAt(),
                items
        );
    }
}
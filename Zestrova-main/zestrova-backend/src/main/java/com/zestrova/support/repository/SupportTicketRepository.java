package com.zestrova.support.repository;

import com.zestrova.support.entity.SupportTicket;
import com.zestrova.support.entity.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SupportTicketRepository
        extends JpaRepository<SupportTicket, UUID> {

    List<SupportTicket> findByCustomerIdOrderByCreatedAtDesc(
            UUID customerId
    );

    List<SupportTicket> findByStatusOrderByCreatedAtDesc(
            TicketStatus status
    );

    List<SupportTicket> findAllByOrderByCreatedAtDesc();
}
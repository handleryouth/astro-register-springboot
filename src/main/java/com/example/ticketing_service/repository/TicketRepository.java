package com.example.ticketing_service.repository;

import com.example.ticketing_service.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TicketRepository extends JpaRepository<Ticket, Long> {

}

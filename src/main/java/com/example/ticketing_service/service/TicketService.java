package com.example.ticketing_service.service;

import com.example.ticketing_service.DTO.TicketDTO;
import com.example.ticketing_service.DTO.TicketDetailDTO;
import com.example.ticketing_service.DTO.TicketResponseDTO;

import java.util.List;
import java.util.Optional;

public interface TicketService {
    List<TicketDTO> getAllTicket();

    Optional<TicketDTO> getTicketById(TicketDetailDTO ticketDetailDTO);

    TicketResponseDTO saveProduct(TicketDTO productDTO);
}

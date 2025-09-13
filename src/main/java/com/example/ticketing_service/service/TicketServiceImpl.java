package com.example.ticketing_service.service;

import com.example.ticketing_service.DTO.TicketDetailDTO;
import com.example.ticketing_service.model.Ticket;
import com.example.ticketing_service.DTO.TicketDTO;
import com.example.ticketing_service.DTO.TicketResponseDTO;
import com.example.ticketing_service.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;

    public TicketServiceImpl(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Override
    public List<TicketDTO> getAllTicket() {
        return ticketRepository.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public Optional<TicketDTO> getTicketById(TicketDetailDTO ticketDetailDTO) {
        return ticketRepository.findById(ticketDetailDTO.getId()).map(this::convertToDTO);
    }

    @Override
    public TicketResponseDTO saveProduct(TicketDTO ticketDTO) {
        Ticket entityTicket = convertToEntity(ticketDTO);
        var ticketResponse = ticketRepository.save(entityTicket);
        return convertToTicketResponseDTO(ticketResponse);
    }

    // Convert Product Entity to ProductDTO
    private TicketDTO convertToDTO(Ticket ticket) {
        TicketDTO ticketDTOInstances = new TicketDTO();
        ticketDTOInstances.setEmail(ticket.getEmail());
        ticketDTOInstances.setFullName(ticket.getFullName());
        ticketDTOInstances.setGithubUsername(ticket.getGithubUsername());
        return ticketDTOInstances;
    }

    private TicketResponseDTO convertToTicketResponseDTO(Ticket ticket) {
        return new TicketResponseDTO(ticket.getId());
    }

    // Convert ProductDTO to Product Entity
    private Ticket convertToEntity(TicketDTO ticketDTO) {
        Ticket ticket = new Ticket();
        ticket.setFullName(ticketDTO.getFullName());
        ticket.setEmail(ticketDTO.getEmail());
        ticket.setGithubUsername(ticketDTO.getGithubUsername());
        return ticket;
    }

}

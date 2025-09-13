package com.example.ticketing_service.controller;

import com.example.ticketing_service.DTO.TicketDTO;
import com.example.ticketing_service.DTO.TicketDetailDTO;
import com.example.ticketing_service.service.TicketService;
import com.example.ticketing_service.utils.GenerateResponse;
import com.example.ticketing_service.utils.GenerateResponseWithData;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ticket")
public class TicketController {
    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping("/create")
    public ResponseEntity<GenerateResponse> createTicket(@Valid @RequestBody TicketDTO ticketDTO) {
        ticketService.saveProduct(ticketDTO);
        var generateResponse = new GenerateResponse();
        generateResponse.setMessage("Success");
        generateResponse.setStatus(201);
        return new ResponseEntity<>(generateResponse, HttpStatus.CREATED);
    }

    @PostMapping("/detail")
    public ResponseEntity<GenerateResponse> getDetailTicket(@Valid @RequestBody TicketDetailDTO ticketDetailDTO) {
        var getByIdResponse = ticketService.getTicketById(ticketDetailDTO);
        var generateResponse = new GenerateResponseWithData();
        generateResponse.setMessage("success");
        generateResponse.setStatus(200);
        generateResponse.setData(getByIdResponse);
        return new ResponseEntity<>(generateResponse, HttpStatus.OK);
    }
}



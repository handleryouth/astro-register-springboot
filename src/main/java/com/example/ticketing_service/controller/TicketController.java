package com.example.ticketing_service.controller;

import com.example.ticketing_service.DTO.CreateTicketDTO;
import com.example.ticketing_service.DTO.TicketDTO;
import com.example.ticketing_service.DTO.TicketDetailDTO;
import com.example.ticketing_service.service.EncryptionService;
import com.example.ticketing_service.service.TicketService;
import com.example.ticketing_service.utils.GenerateResponse;
import com.example.ticketing_service.utils.GenerateResponseWithData;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

@RestController
@RequestMapping("/api/ticket")
public class TicketController {
    private final TicketService ticketService;

    @Autowired
    private EncryptionService encryptionService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping("/create")
    public ResponseEntity<GenerateResponse> createTicket(@Valid @RequestBody TicketDTO ticketDTO) throws Exception {
        var ticketResponse = ticketService.saveProduct(ticketDTO);
        var generateResponse = new GenerateResponseWithData();
        generateResponse.setMessage("Success");
        generateResponse.setStatus(201);
        var encryptedId = encryptionService.encrypt(ticketResponse.id().toString());
        generateResponse.setData(new CreateTicketDTO(encryptedId));
        return new ResponseEntity<>(generateResponse, HttpStatus.CREATED);
    }

    @PostMapping("/detail")
    public ResponseEntity<GenerateResponse> getDetailTicket(@Valid @RequestBody TicketDetailDTO ticketDetailDTO) throws InvalidAlgorithmParameterException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, BadPaddingException, InvalidKeyException {
        var decryptedToken = encryptionService.decrypt(ticketDetailDTO.getId());
        var convertedLong = Long.parseLong(decryptedToken);
        var getByIdResponse = ticketService.getTicketById(convertedLong);
        var generateResponse = new GenerateResponseWithData();
        generateResponse.setMessage("success");
        generateResponse.setStatus(200);
        generateResponse.setData(getByIdResponse);
        return new ResponseEntity<>(generateResponse, HttpStatus.OK);
    }
}



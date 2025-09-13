package com.example.ticketing_service.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class TicketDetailDTO {

    @NotNull(message = "ID harus diisi!")
    private String id;

    public String getId() {
        return id;
    }
}

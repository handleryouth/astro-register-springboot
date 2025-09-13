package com.example.ticketing_service.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class TicketDetailDTO {

    @NotNull(message = "ID harus diisi!")
    @Min(1)
    private Long id;

    public Long getId() {
        return id;
    }
}

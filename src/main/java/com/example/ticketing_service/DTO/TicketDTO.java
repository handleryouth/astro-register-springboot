package com.example.ticketing_service.DTO;

/*

Java record: A Java feature that automatically generates constructors, getters, toString(), equals(), and hashCode(), making it ideal for use as a DTO to transfer data between the server and client.
 */

import com.example.ticketing_service.model.Ticket;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TicketDTO {
    @NotBlank(message = "Full name required!")
    private String fullName;

    @NotBlank(message = "Email is required!")
    @Email(message = "Must be a valid email!")
    private String email;

    @NotBlank(message = "Github Username is required!")
    private String githubUsername;

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getGithubUsername() {
        return githubUsername;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setGithubUsername(String githubUsername) {
        this.githubUsername = githubUsername;
    }
}

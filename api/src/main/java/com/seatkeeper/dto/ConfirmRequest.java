package com.seatkeeper.dto;


import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import java.util.List;


@Data
public class ConfirmRequest {
    @NotEmpty
    private List<String> seats;
}
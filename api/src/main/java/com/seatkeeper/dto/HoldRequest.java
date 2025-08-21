package com.seatkeeper.dto;


import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import java.util.List;


@Data
public class HoldRequest {
    @NotEmpty
    private List<String> seats; // ["R3-C5","R3-C6"]
}
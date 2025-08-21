package com.seatkeeper.dto;


import jakarta.validation.constraints.*;
import lombok.Data;


@Data
public class CreateEventRequest {
    @NotBlank private String name;
    @NotBlank private String venue;
    @Min(1) private int rows;
    @Min(1) private int cols;
}
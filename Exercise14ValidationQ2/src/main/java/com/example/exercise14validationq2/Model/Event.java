package com.example.exercise14validationq2.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Event {

    @NotBlank(message = "ID should be not empty")
    @Size(min = 2, message = "ID length should be more than or equal 2")
    private String id;

    @NotEmpty(message = "Description should be not empty")
    @Size(min = 15, message = "Description length should be more than or equal 15")
    private String description;

    @NotNull(message = "Capacity should be not empty")
    @Min(value = 26, message = "Capacity should be more than 25")
    private Integer capacity;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;
}

package com.example.exercise14validationq1.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Project {

    @NotBlank(message = "ID should be not empty")
    @Size(min = 2 , message = "ID length should be more than or equal  2 ")
    private String id;

    @NotEmpty(message = "Title should be not empty")
    @Size(min = 8,message = "Title length should be more than or equal 8")
    private String title;

    @NotEmpty(message = "Description should be not empty")
    @Size(min = 15 , message = "Description length should be more than or equal 15")
    private String description;

    @NotEmpty(message = "status should be not empty")
    @Pattern(regexp = "^(Not started|In progress|Completed)$" , message = "Status should be Not started or In progress or Completed")
    private String status;

    @NotEmpty(message = "Company name should be not empty")
    @Size(min = 6 , message = "Company name length should be more than or equal 6")
    private String companyName;
}

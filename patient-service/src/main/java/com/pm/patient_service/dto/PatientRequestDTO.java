package com.pm.patient_service.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.pm.patient_service.dto.Validation.CreatePatientValidationGroup;
import com.pm.patient_service.dto.Validation.UpdatePatientValidationGroup;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;


import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
public class PatientRequestDTO {

    @NotBlank(message = "Name is required.",groups = {CreatePatientValidationGroup.class,UpdatePatientValidationGroup.class})
    @Size(max = 100, message = "Name cannot exceed 100 characters.",groups = {CreatePatientValidationGroup.class,UpdatePatientValidationGroup.class})
    private String name;

    @NotBlank(message = "Email is required.",groups = {CreatePatientValidationGroup.class,UpdatePatientValidationGroup.class})
    @Email(message = "Email should be valid.",
            regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
            groups = {CreatePatientValidationGroup.class,UpdatePatientValidationGroup.class})
    private String email;
    @NotBlank(message = "Address can't be null.",groups = {CreatePatientValidationGroup.class,UpdatePatientValidationGroup.class})
    private String address;

    @NotNull(message = "Date of Birth is required.",groups = {CreatePatientValidationGroup.class,UpdatePatientValidationGroup.class})
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateOfBirth;

    @NotNull(groups = CreatePatientValidationGroup.class, message = "Registered date is required.")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate registeredDate;
}

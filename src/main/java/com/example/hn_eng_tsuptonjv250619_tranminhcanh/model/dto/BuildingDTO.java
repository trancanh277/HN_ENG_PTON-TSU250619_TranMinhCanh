package com.example.hn_eng_tsuptonjv250619_tranminhcanh.model.dto;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class BuildingDTO {
    @NotBlank(message = "Building name is required")
    private String buildingName;

    @NotNull(message = "Building area is required")
    private Double buildingArea;

    @NotBlank(message = "Area unit is required")
    private String areaUnit;

    @NotNull(message = "Start date is required")
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate startDate;

    @NotNull(message = "Time is required")
    private int time;

    @NotBlank(message = "Time unit is required")
    private String timeUnit;


    private MultipartFile designImage;

    @NotBlank(message = "Content is required")
    private String content;
    private Byte status;
}

package com.example.PatientHealthReportGenerateSystem.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HealthReport {

    private Double bpAvg;
    private Double sugarAvg;
    private Double tempAvg;
    private String bpAlert;
    private String sugarAlert;
    private String tempAlert;
}

package com.example.PatientHealthReportGenerateSystem.controller;

import com.example.PatientHealthReportGenerateSystem.dto.HealthReport;
import com.example.PatientHealthReportGenerateSystem.entity.Patient;
import com.example.PatientHealthReportGenerateSystem.service.PatientService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Patients")
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service){
        this.service=service;
    }

    @PostMapping("/add")
    public Patient add(@RequestBody Patient data){
        return service.addPatient(data);
    }

    @GetMapping("/{id}")
    public Patient getById(@PathVariable Long id){
        return service.getById(id);
    }

    @GetMapping("/name/{name}")
    public Patient getByName(@PathVariable String name){
        return service.getByName(name);
    }

    @GetMapping("/report/{id}")
    public HealthReport generateReport(@PathVariable Long id){
        return service.generateReport(id);
    }


}

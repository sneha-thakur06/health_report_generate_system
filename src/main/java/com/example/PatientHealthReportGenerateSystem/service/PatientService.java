package com.example.PatientHealthReportGenerateSystem.service;
import com.example.PatientHealthReportGenerateSystem.dto.HealthReport;
import com.example.PatientHealthReportGenerateSystem.entity.Patient;
import com.example.PatientHealthReportGenerateSystem.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository repo;

    public PatientService(PatientRepository repo) {
        this.repo=repo;
    }

    public Patient addPatient(Patient data){
        return repo.save(data);
    }

    public Patient getById(Long id){
        return repo.findById(id)
                .orElseThrow(()-> new RuntimeException("Patient not found"));
    }

    public Patient getByName(String name){
        return repo.findByName(name)
                .orElseThrow(()-> new RuntimeException("Patient not found with this name..."));
    }

    public double average(List<Float> arr){
        double sum=0;
        for(float v: arr){
            sum+=v;
        }
        return sum/arr.size();
    }

    public String bpAlert(List<Float> arr){
        for(float f:arr){
            if(f> 120) return "High Bp";
            if(f<90) return "Low Bp";
        }
        return "Average bp";
    }

    public String sugarAlert(List<Float> arr){
        for(float v:arr){
            if(v>140) return "High Sugar";
            if(v<70) return "Low Sugar";
        }
        return "Normal Sugar";
    }
    public String tempAlter(List<Float> arr){
        for(float v: arr){
            if(v>100) return "Fever";
            if(v<96) return "Low Temperature";
        }
        return "Normal Temperature";
    }

    public HealthReport generateReport(Long id){
        Patient data= getById(id);
        double bpAvg= average(data.getBp());
        double sugarAvg = average(data.getSugar());
        double tempAvg= average(data.getTemp());

        String bpAlert = bpAlert(data.getBp());
        String sugarAlert = sugarAlert(data.getSugar());
        String tempAlert = tempAlter(data.getTemp());

        return new HealthReport(
                bpAvg, sugarAvg, tempAvg,
                bpAlert, sugarAlert,tempAlert
        );
    }



}
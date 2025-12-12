package com.example.PatientHealthReportGenerateSystem.repository;


import com.example.PatientHealthReportGenerateSystem.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    Optional<Patient> findByName(String name);
}

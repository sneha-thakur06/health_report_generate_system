package com.example.PatientHealthReportGenerateSystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.boot.models.annotations.spi.ColumnDetails;
import org.jspecify.annotations.Nullable;

import java.util.List;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String name;

    @Column(nullable = false)
    private Integer age;

    @ElementCollection
   private List<Float> bp;

    @ElementCollection
    private List<Float> sugar;

    @ElementCollection
    private List<Float> temp;


}

package com.example.jpa_mappings.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime appointmentTime;

    @Column
    private String reason;

    @ManyToOne//many appointments corresponding to one patient
    //@ManyToOne mei koi cascading define nahi ki kyuki we dont want ki agar ek appointment delete hojaye toh uske corresponding patient bhi delete hojaye, because ek appointment mei ek patient hai lekin uss patient ke aur bhi appointments ho sakte hain
    @JoinColumn(name = "patient_id", nullable = false)//a patient is required for an appointment so nullable = false
    @JsonIgnore
    private Patient patient;

    @ManyToOne
    //same reason for not defining cascade as above
    @JoinColumn(nullable = false)
    private Doctor doctor;
}

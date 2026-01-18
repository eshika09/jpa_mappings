package com.example.jpa_mappings.demo.service;

import com.example.jpa_mappings.demo.entity.Appointment;
import com.example.jpa_mappings.demo.entity.Doctor;
import com.example.jpa_mappings.demo.entity.Patient;
import com.example.jpa_mappings.demo.repository.AppointmentRepository;
import com.example.jpa_mappings.demo.repository.DoctorRepository;
import com.example.jpa_mappings.demo.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    @Transactional
    public Appointment createNewAppointment(Appointment appointment, Long doctorId, Long patientId){
        Doctor doctor=doctorRepository.findById(doctorId).orElseThrow(()->new RuntimeException("Doctor not found!"));
        Patient patient=patientRepository.findById(patientId).orElseThrow();

        if(appointment.getId()!=null){
            throw new IllegalArgumentException("Appointment already exists so new appointment cannot be created using this");
        }

        appointment.setPatient(patient);//because appointment is the owning side of the relationship between patient and appointment
        appointment.setDoctor(doctor);//because appointment is the owning side of the relationship between doctor and appointment

        patient.getAppointments().add(appointment);
        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment reassignAppointmentToAnotherDoctor(Long appointmentId, Long doctorId){
        Appointment appointment =appointmentRepository.findById(appointmentId).orElseThrow();//this is in the persistent state kyuki isko repository se bulaya hai
        Doctor doctor=doctorRepository.findById(doctorId).orElseThrow();//this is also persistent state
        appointment.setDoctor(doctor);//this will happen kyuki both are in persistent state
        doctor.getAppointments().add(appointment);//just for bidirectional consistency
        return appointment;
    }
}

package com.example.jpa_mappings.demo.controller;

import com.example.jpa_mappings.demo.entity.Appointment;
import com.example.jpa_mappings.demo.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {
    @Autowired
    private final AppointmentService appointmentService;

    @PostMapping("/doctor/{doctorId}/patient/{patientId}")
    public Appointment createNewAppointment(@RequestBody Appointment appointment, @PathVariable Long doctorId, @PathVariable Long patientId){
        return appointmentService.createNewAppointment(appointment, doctorId, patientId);
    }

    @PutMapping("/appointment/{appointmentId}/doctor/{doctorId}")
    public Appointment reassignAppointmentToAnotherDoctor(@PathVariable Long appointmentId, @PathVariable Long doctorId){
        return appointmentService.reassignAppointmentToAnotherDoctor(appointmentId, doctorId);
    }

}

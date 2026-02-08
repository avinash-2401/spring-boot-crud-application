package com.example.demo.Controller;

import com.example.demo.Model.Appointment;
import com.example.demo.Model.Patient;
import com.example.demo.Service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/appointment")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appoitmentService;

    @PostMapping
    public Appointment appointmentcreated(@RequestBody Appointment appointment){
        return appoitmentService.createAppointment(appointment) ;
    }
    @GetMapping
    public List<Appointment> appointmentList() {
        return appoitmentService.getAllAppointment();
    }
    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable long id) {
        return appoitmentService.getAppointmentById(id) ;
    }
    @DeleteMapping("/{id}")
    public void deletAppointmentById(@PathVariable long id) {
        appoitmentService.deleteAppointment(id);
    }
    @PutMapping("/{id}")
    public Appointment updateAppointmentById(@PathVariable long id,@RequestBody Appointment appointment) {

        return appoitmentService.updateAppointmentById(id,appointment);
    }
}

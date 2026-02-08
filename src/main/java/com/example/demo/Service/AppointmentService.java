package com.example.demo.Service;

import com.example.demo.Model.Appointment;
import com.example.demo.Repository.AppointmentRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepo appointmentRepo;


    public Appointment createAppointment(Appointment appointment) {
        return appointmentRepo.save(appointment);
    }

    public List<Appointment> getAllAppointment() {
        return appointmentRepo.findAll();
    }

    public Appointment getAppointmentById(long id) {
        return appointmentRepo.findById(id).orElseThrow(() -> new RuntimeException("Appointment not found !!!!" + id));
    }

    public void deleteAppointment(long id) {
        appointmentRepo.deleteById(id);
    }

    public Appointment updateAppointmentById(long id, Appointment request) {
        Appointment appointment = appointmentRepo.findById(id).orElseThrow(() -> new RuntimeException("Appointment not found" + id));
        appointment.setDate(request.getDate());
        appointment.setDay(request.getDay());

        return appointmentRepo.save(appointment);
    }
}


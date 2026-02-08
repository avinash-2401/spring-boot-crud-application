package com.example.demo.Controller;

import com.example.demo.Model.Doctor;
import com.example.demo.Model.Patient;
import com.example.demo.Service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.print.Doc;
import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @GetMapping
    public List<Doctor> getDoctor() {
        return doctorService.getAllDoctor() ;
    }

    @PostMapping
    public Doctor creatDoctor(@RequestBody Doctor doctor) {
        return doctorService.createDoctor(doctor);
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable long id) {
        return doctorService.findDoctorById(id);
    }

    @DeleteMapping("/{id}")
    public void deletDoctortById(@PathVariable  long id) {
        doctorService.deletDoctorById(id);

    }

    @PutMapping("/{id}")
    public Doctor updateDoctorById(@PathVariable long id , @RequestBody Doctor doctor) {
        return doctorService.updateDoctorById(id , doctor);
    }
}
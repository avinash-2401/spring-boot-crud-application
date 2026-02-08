package com.example.demo.Controller;

import com.example.demo.Model.Patient;
import com.example.demo.Service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patient")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;


    @GetMapping
    public List<Patient> getPatient() {
        return patientService.getAllPatients();
    }

    @PostMapping
    public Patient creatPatient(@RequestBody Patient patient) {
        return patientService.creatPatient(patient);

    }

    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable long id) {
        return patientService.findPatientById(id);
    }

    @DeleteMapping("/{id}")
    public void deletPatientById(@PathVariable long id) {
        patientService.deletPatientById(id);
    }

    @PutMapping("/{id}")
    public Patient updatePatientById(@PathVariable long id , @RequestBody Patient patient) {

        return patientService.updatePatientById(id, patient);


    }
}

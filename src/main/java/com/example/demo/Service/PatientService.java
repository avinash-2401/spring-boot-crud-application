package com.example.demo.Service;

import com.example.demo.Model.Patient;
import com.example.demo.Repository.PatientRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
@RequiredArgsConstructor
public class PatientService {

   private final PatientRepo patientRepo;


    public List<Patient> getAllPatients() {
        return patientRepo.findAll();
    }

    public Patient creatPatient(Patient patient) {
       return patientRepo.save(patient);
    }

    public Patient findPatientById(long id) {
        return patientRepo.findById(id).orElseThrow(()-> new RuntimeException("Patient Not found"));
    }

    public void deletPatientById(long id) {
        patientRepo.deleteById(id);
    }

    public Patient updatePatientById(long id, Patient updatedPatient) {
        Patient existingPatient = patientRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Patient not found with id: " + id));

        existingPatient.setName(updatedPatient.getName());
        existingPatient.setAge(updatedPatient.getAge());

        return patientRepo.save(existingPatient);
    }

}

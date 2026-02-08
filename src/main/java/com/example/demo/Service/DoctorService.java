package com.example.demo.Service;

import com.example.demo.Model.Doctor;
import com.example.demo.Repository.DoctorRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepo doctorRepo;

 //Find All Doctors
    public List<Doctor> getAllDoctor() {
        return doctorRepo.findAll();

    }
 //Create Doctor
    public Doctor createDoctor(Doctor doctor) {
        return doctorRepo.save(doctor);
    }

    public Doctor findDoctorById(long id) {
        return doctorRepo.findById(id).orElseThrow(()->new RuntimeException("Doctor Not Exits With this ID"+ id));
    }

    public void deletDoctorById(long id) {
        doctorRepo.deleteById(id);
    }

    public Doctor updateDoctorById(long id, Doctor updateDoctor) {
        Doctor exitDoctor = doctorRepo.findById(id).orElseThrow(()->new RuntimeException("Docotr not found"+id));
        exitDoctor.setName(updateDoctor.getName());
        exitDoctor.setAge(updateDoctor.getAge());
        exitDoctor.setSpecialist(updateDoctor.getSpecialist());

        return doctorRepo.save(exitDoctor);

    }
}

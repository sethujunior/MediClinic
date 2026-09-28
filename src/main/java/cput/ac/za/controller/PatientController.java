package cput.ac.za.controller;


import cput.ac.za.domain.Patient;
import cput.ac.za.service.IPatientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private IPatientService patientService;

    public PatientController(IPatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping("/create")
    public Patient create(@RequestBody Patient patient) {
        return patientService.create(patient);
    }

    @GetMapping("/read/{id}")
    public Patient read(@PathVariable Long id) {
        return patientService.read(id);
    }

    @PutMapping("/update")
    public Patient update(@RequestBody Patient patient) {
        return patientService.update(patient);
    }

    @DeleteMapping("/delete/{id}")
    public boolean delete(@PathVariable Long id) {
        return patientService.delete(id);
    }

    @GetMapping("/all")
    public List<Patient> getAll() {
        return patientService.getAll();
    }

    @GetMapping("/user/{userID}")
    public Patient findByUserID(@PathVariable Long userID) {
        return patientService.findByUserID(userID);
    }
    @GetMapping("/doctor/{doctorID}")
    public List<Patient> findByDoctorID(@PathVariable Long doctorID) {
        return patientService.findDistinctByAppointments_Doctor_DoctorID(doctorID);
    }

}

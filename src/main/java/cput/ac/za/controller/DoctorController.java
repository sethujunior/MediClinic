package cput.ac.za.controller;


import cput.ac.za.domain.Doctor;
import cput.ac.za.service.IDoctorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    private IDoctorService doctorService;

    public DoctorController(IDoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @PostMapping("/create")
    public Doctor create(@RequestBody Doctor doctor) {
        return doctorService.create(doctor);
    }

    @GetMapping("/read/{id}")
    public Doctor read(@PathVariable Long id) {
        return doctorService.read(id);
    }

    @PutMapping("/update")
    public Doctor update(@RequestBody Doctor doctor) {
        return doctorService.update(doctor);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        doctorService.delete(id);
    }

    @GetMapping("/all")
    public List<Doctor> getAll() {
        return doctorService.getAll();
    }

    @GetMapping("/user/{userID}")
    public Doctor findByUserID(@PathVariable Long userID) {
        return doctorService.findByUserID(userID);
    }

}

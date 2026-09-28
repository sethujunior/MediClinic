package cput.ac.za.controller;

import cput.ac.za.domain.Medication;
import cput.ac.za.service.IMedication;
import cput.ac.za.service.MedicationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medication")
public class MedicationController {

    private IMedication medicationService;
    public MedicationController(MedicationService medicationService) {
        this.medicationService = medicationService;
    }

    @PostMapping("create")
    public Medication create(@RequestBody Medication medication) {
        return medicationService.create(medication);
    }

    @GetMapping("/read/{id}")
    public Medication read(@PathVariable Long id) {
        return medicationService.read(id);
    }

    @PutMapping("update")
    public Medication update(@RequestBody Medication medication) {
        return medicationService.update(medication);
    }

    @DeleteMapping("/delete/{id}")
    public boolean delete(@PathVariable Long id) {
        return medicationService.delete(id);
    }

    @GetMapping("/all")
    public List<Medication> all() {
        return medicationService.getAll();
    }

}

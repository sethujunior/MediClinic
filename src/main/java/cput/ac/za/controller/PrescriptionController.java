package cput.ac.za.controller;

import cput.ac.za.domain.Prescription;
import cput.ac.za.service.IPrescriptionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prescription")
public class PrescriptionController {

    private IPrescriptionService prescriptionService;

    public PrescriptionController(IPrescriptionService prescriptionService) {
        this.prescriptionService = prescriptionService;
    }

    @PostMapping("/create")
    public Prescription create(@RequestBody Prescription prescription) {
        return prescriptionService.create(prescription);
    }

    @GetMapping("/read/{id}")
    public Prescription read(@PathVariable Long id) {
        return prescriptionService.read(id);
    }

    @PutMapping("/update")
    public Prescription update(@RequestBody Prescription prescription) {
        return prescriptionService.update(prescription);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        prescriptionService.delete(id);
    }

    @GetMapping("/all")
    public List<Prescription> getAll() {
        return prescriptionService.getAll();
    }

}

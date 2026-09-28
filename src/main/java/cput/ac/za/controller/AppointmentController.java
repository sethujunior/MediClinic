package cput.ac.za.controller;

import cput.ac.za.domain.Appointment;
import cput.ac.za.domain.Status;
import cput.ac.za.service.IAppointmentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("appointments")
public class AppointmentController {

    private IAppointmentService appointmentService;

    public AppointmentController(IAppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping("/create")
    public Appointment create(@RequestBody Appointment appointment) {
        return appointmentService.create(appointment);
    }

    @GetMapping("/read/{id}")
    public Appointment read(@PathVariable Long id) {
        return appointmentService.read(id);
    }

    @PutMapping("/update")
    public Appointment update(@RequestBody Appointment appointment) {
        return appointmentService.update(appointment);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        appointmentService.delete(id);
    }

    @GetMapping("/all")
    public List<Appointment> getAll() {
        return appointmentService.getAll();
    }
    @GetMapping("/patient/{patientID}")
    public List<Appointment> findByPatientID(@PathVariable Long patientID) {
        return appointmentService.findByPatientID(patientID);
    }
    @GetMapping("/doctor/{doctorID}")
    public List<Appointment> findByDoctorID(@PathVariable Long doctorID) {
        return appointmentService.findByDoctor_doctorID(doctorID);
    }
    @PutMapping("/{appointmentID}/status")
    public Appointment updateStatus(
            @PathVariable Long appointmentID,
            @RequestParam Status status) {

        return appointmentService.updateStatus(appointmentID, status);
    }


}

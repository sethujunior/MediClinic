package cput.ac.za.service;

import cput.ac.za.domain.Appointment;
import cput.ac.za.domain.Status;
import cput.ac.za.repository.AppointmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService implements IAppointmentService{

    private AppointmentRepository appointmentRepository;

    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @Override
    public Appointment create(Appointment appointment) {
        if (appointmentRepository.existsByDoctorAndDateAndTime(
                appointment.getDoctor(),
                appointment.getDate(),
                appointment.getTime())) {
            throw new IllegalArgumentException("Doctor already has an appointment at this time.");
        }
        return appointmentRepository.save(appointment);
    }

    @Override
    public Appointment read(Long aLong) {
        return appointmentRepository.findById(aLong).orElse(null);
    }

    @Override
    public Appointment update(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    @Override
    public boolean delete(Long aLong) {
        appointmentRepository.deleteById(aLong);
        return true;
    }

    @Override
    public List<Appointment> getAll() {
        return appointmentRepository.findAll();
    }

    @Override
    public List<Appointment> findByPatientID(Long patientID) {
        return appointmentRepository.findByPatient_patientID(patientID);
    }

    @Override
    public List<Appointment> findByDoctor_doctorID(Long doctorID) {
        return appointmentRepository.findByDoctor_doctorID(doctorID);
    }

    @Override
    public Appointment updateStatus(Long appointmentID, Status status) {
        Appointment appointment = appointmentRepository
                .findById(appointmentID)
                .orElse(null);

        if (appointment == null) {
            return null;
        }

        Appointment updatedAppointment = new Appointment.Builder()
                .copy(appointment)
                .setStatus(status)
                .build();

        return appointmentRepository.save(updatedAppointment);
    }
}

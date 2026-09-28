package cput.ac.za.service;

import cput.ac.za.domain.Appointment;
import cput.ac.za.domain.Status;

import java.util.List;

public interface IAppointmentService extends IService<Appointment, Long> {

    List<Appointment> findByPatientID(Long patientID);
    List<Appointment> findByDoctor_doctorID(Long doctorID);
    Appointment updateStatus(Long appointmentID, Status status);

}

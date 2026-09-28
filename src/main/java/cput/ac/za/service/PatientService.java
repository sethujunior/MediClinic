package cput.ac.za.service;

import cput.ac.za.domain.Patient;
import cput.ac.za.repository.PatientRepository;
import cput.ac.za.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService implements IPatientService {

    private PatientRepository patientRepository;
    private UserRepository userRepository;

    public PatientService(PatientRepository patientRepository,
                          UserRepository userRepository) {
        this.patientRepository = patientRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Patient create(Patient patient) {
        return patientRepository.save(patient);
    }

    @Override
    public Patient read(Long patientID) {
        return patientRepository.findById(patientID).orElse(null);
    }

    @Override
    public Patient update(Patient patient) {
        return patientRepository.save(patient);
    }

    @Override
    @Transactional
    public boolean delete(Long patientID) {

        Patient patient =
                patientRepository.findById(patientID).orElse(null);

        if (patient == null) {
            return false;
        }

        // Do not delete patient if appointments still reference them.
        if (patient.getAppointments() != null &&
                !patient.getAppointments().isEmpty()) {

            return false;
        }

        long userID =
                patient.getUser().getUserID();

        // Patient must be deleted first because it references User.
        patientRepository.delete(patient);

        userRepository.deleteById(userID);

        return true;
    }

    @Override
    public List<Patient> getAll() {
        return patientRepository.findAll();
    }

    @Override
    public Patient findByUserID(Long userID) {
        return patientRepository.findByUser_UserID(userID).orElse(null);
    }

    @Override
    public List<Patient> findDistinctByAppointments_Doctor_DoctorID(Long doctorID) {
        return patientRepository
                .findDistinctByAppointments_Doctor_DoctorID(doctorID);
    }
}
package cput.ac.za.service;

import cput.ac.za.domain.Doctor;
import cput.ac.za.domain.User;
import cput.ac.za.repository.DoctorRepository;
import cput.ac.za.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DoctorService implements IDoctorService {

    private DoctorRepository doctorRepository;
    private UserRepository userRepository;

    public DoctorService(DoctorRepository doctorRepository, UserRepository userRepository) {
        this.doctorRepository = doctorRepository;
        this.userRepository = userRepository;
    }

    public Doctor create(Doctor doctor) {
        User user = userRepository.findById(
                doctor.getUser().getUserID()).orElseThrow(() -> new RuntimeException("User not found"));

        Doctor doctorWithUser = new Doctor.Builder()
                .copy(doctor)
                .setUser(user)
                .build();
        return doctorRepository.save(doctorWithUser);
    }

    @Override
    public Doctor read(Long doctorID) {
        return doctorRepository.findById(doctorID).orElse(null);
    }

    @Override
    public Doctor update(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    @Override
    public boolean delete(Long doctorID) {
        doctorRepository.deleteById(doctorID);
        return true;
    }

    @Override
    public List<Doctor> getAll() {
        return doctorRepository.findAll();
    }

    @Override
    public Doctor findByUserID(Long userID) {
        return doctorRepository
                .findByUser_UserID(userID)
                .orElse(null);
    }
}

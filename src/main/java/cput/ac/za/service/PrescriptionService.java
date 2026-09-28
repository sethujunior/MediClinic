package cput.ac.za.service;

import cput.ac.za.domain.Prescription;
import cput.ac.za.repository.PrescriptionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrescriptionService implements IPrescriptionService {

    private PrescriptionRepository prescriptionRepository ;

    public PrescriptionService(PrescriptionRepository prescriptionRepository) {
        this.prescriptionRepository = prescriptionRepository;
    }

    @Override
    public Prescription create(Prescription prescription) {
        return prescriptionRepository.save(prescription);
    }

    @Override
    public Prescription read(Long aLong) {
        return prescriptionRepository.findById(aLong).orElse(null);
    }

    @Override
    public Prescription update(Prescription prescription) {
        return prescriptionRepository.save(prescription);
    }

    @Override
    public boolean delete(Long aLong) {
        prescriptionRepository.deleteById(aLong);
        return true;
    }

    @Override
    public List<Prescription> getAll() {
        return prescriptionRepository.findAll();
    }

}

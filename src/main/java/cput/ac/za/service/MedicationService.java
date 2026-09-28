package cput.ac.za.service;

import cput.ac.za.domain.Medication;
import cput.ac.za.repository.MedicationRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MedicationService implements IMedication {

    private MedicationRepository medicationRepository;
    public MedicationService(MedicationRepository medicationRepository) {
        this.medicationRepository = medicationRepository;
    }

    @Override
    public Medication create(Medication medication) {
        return medicationRepository.save(medication);
    }

    @Override
    public Medication read(Long aLong) {
        return medicationRepository.findById(aLong).orElse(null);
    }

    @Override
    public Medication update(Medication medication) {
        return medicationRepository.save(medication);
    }

    @Override
    public boolean delete(Long aLong) {
        medicationRepository.deleteById(aLong);
        return true;
    }

    @Override
    public List<Medication> getAll() {
        return medicationRepository.findAll();
    }
}

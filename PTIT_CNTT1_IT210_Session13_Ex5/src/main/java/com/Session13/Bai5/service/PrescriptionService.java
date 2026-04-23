package com.Session13.Bai5.service;

import com.Session13.Bai5.model.Prescription;
import com.Session13.Bai5.repository.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PrescriptionService {
    @Autowired
    private PrescriptionRepository repository;

    public List<Prescription> getAll() { return repository.findAll(); }

    public List<Prescription> searchByPatient(String code) { return repository.findByPatientCode(code); }

    public void createPrescription(Prescription p) {
        p.getDetails().removeIf(d -> d.getQuantity() == null || d.getQuantity() <= 0);
        repository.save(p);
    }
}
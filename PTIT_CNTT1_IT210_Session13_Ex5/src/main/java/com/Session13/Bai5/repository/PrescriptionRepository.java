package com.Session13.Bai5.repository;

import com.Session13.Bai5.model.Prescription;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PrescriptionRepository {
    @Autowired
    private SessionFactory sessionFactory;

    public List<Prescription> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Prescription", Prescription.class).list();
    }

    public List<Prescription> findByPatientCode(String code) {
        return sessionFactory.getCurrentSession()
                .createQuery("from Prescription p where p.patientCode like :code", Prescription.class)
                .setParameter("code", "%" + code + "%")
                .list();
    }

    public void save(Prescription p) {
        sessionFactory.getCurrentSession().persist(p);
    }
}

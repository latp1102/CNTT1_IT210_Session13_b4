package org.example.session13_b4.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.session13_b4.entity.Medicine;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class MedicineRepository {
    @PersistenceContext
    private EntityManager entityManager;
    public List<Medicine> findAll(LocalDate today) {
        String hql = "from Medicine m where m.expiryDate < :today";
        return entityManager.createQuery(hql, Medicine.class).setParameter("today", today).getResultList();
    }
}

package com.klef.fsd.exam.service;

import org.hibernate.Session;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.klef.fsd.exam.entity.Delivery;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Service
public class DeliveryService {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public String insertDelivery(Delivery delivery) {
        Session session = entityManager.unwrap(Session.class);
        session.persist(delivery);
        return "Delivery inserted successfully";
    }

    @Transactional
    public String deleteDeliveryById(Integer deliveryId) {
        Session session = entityManager.unwrap(Session.class);
        int rowsAffected = session.createMutationQuery("delete from Delivery d where d.deliveryId = ?1")
                .setParameter(1, deliveryId)
                .executeUpdate();

        if (rowsAffected == 0) {
            return "No delivery found for the given ID";
        }
        return "Delivery deleted successfully";
    }
}

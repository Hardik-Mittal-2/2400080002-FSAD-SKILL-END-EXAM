package com.klef.fsad.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.model.Delivery;

public interface DeliveryRepository extends JpaRepository<Delivery, Integer>
{

}
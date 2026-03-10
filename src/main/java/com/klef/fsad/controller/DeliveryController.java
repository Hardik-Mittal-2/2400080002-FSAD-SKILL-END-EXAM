package com.klef.fsad.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.model.Delivery;
import com.klef.fsad.service.DeliveryService;

@RestController
@RequestMapping("/delivery")
public class DeliveryController 
{
    @Autowired
    private DeliveryService deliveryService;

    @PostMapping("/add")
    public String addDelivery(@RequestBody Delivery delivery)
    {
        return deliveryService.addDelivery(delivery);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteDelivery(@PathVariable int id)
    {
        return deliveryService.deleteDelivery(id);
    }
}
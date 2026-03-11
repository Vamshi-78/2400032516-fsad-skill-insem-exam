package com.klu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.entity.Delivery;
import com.klu.repository.DeliveryRepository;

@Service
public class DeliveryService 
{
    @Autowired
    private DeliveryRepository deliveryRepository;

    public String addDelivery(Delivery delivery)
    {
        deliveryRepository.save(delivery);
        return "Delivery Added Successfully";
    }

    public String deleteDelivery(int id)
    {
        deliveryRepository.deleteById(id);
        return "Delivery Deleted Successfully";
    }
}
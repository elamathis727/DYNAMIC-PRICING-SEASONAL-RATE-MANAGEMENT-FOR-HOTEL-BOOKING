package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.DynamicPricing;
import com.examly.springapp.repository.DynamicPricingRepo;

@Service
public class DynamicPricingServiceImpl implements DynamicPricingService {

    @Autowired
    private DynamicPricingRepo dynamicPricingRepo;

    @Override
    public DynamicPricing createPricing(DynamicPricing pricing) {
        return dynamicPricingRepo.save(pricing);
    }
}

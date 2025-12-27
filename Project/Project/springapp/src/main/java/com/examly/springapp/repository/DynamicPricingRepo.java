package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.examly.springapp.model.DynamicPricing;

public interface DynamicPricingRepo extends JpaRepository<DynamicPricing, Long>{
    
}

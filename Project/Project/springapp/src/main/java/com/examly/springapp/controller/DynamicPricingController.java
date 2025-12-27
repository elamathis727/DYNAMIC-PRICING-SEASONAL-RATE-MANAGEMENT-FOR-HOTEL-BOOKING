package com.examly.springapp.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.DynamicPricing;
import com.examly.springapp.service.DynamicPricingService;

@RestController
@RequestMapping("/api/dynamic-pricing")
public class DynamicPricingController {

    @Autowired
    private DynamicPricingService dynamicPricingService;

    @PostMapping
    public ResponseEntity<DynamicPricing> create(
            @RequestBody(required = false) DynamicPricing pricing) {

        if (pricing == null) {
            return ResponseEntity.badRequest().build();
        }

        return new ResponseEntity<>(
                dynamicPricingService.createPricing(pricing),
                HttpStatus.CREATED);
    }
}

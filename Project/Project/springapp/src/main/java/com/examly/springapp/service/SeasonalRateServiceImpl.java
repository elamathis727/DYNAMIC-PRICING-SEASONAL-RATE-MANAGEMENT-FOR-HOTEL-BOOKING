package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.SeasonalRate;
import com.examly.springapp.repository.SeasonalRateRepo;

@Service
public class SeasonalRateServiceImpl implements SeasonalRateService {

  @Autowired
  private SeasonalRateRepo seasonalRateRepo;

  @Override
  public SeasonalRate createSeasonalRate(SeasonalRate rate) {
    return seasonalRateRepo.save(rate);
  }
}
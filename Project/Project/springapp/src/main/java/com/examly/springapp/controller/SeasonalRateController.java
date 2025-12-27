package com.examly.springapp.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.SeasonalRate;
import com.examly.springapp.service.SeasonalRateService;
@RestController
@RequestMapping("/api/seasonal-rates")
public class SeasonalRateController {

  @Autowired
  private SeasonalRateService seasonalRateService;

  @PostMapping
  public ResponseEntity<SeasonalRate> create(
      @RequestBody(required = false) SeasonalRate rate) {

    if (rate == null) {
      return ResponseEntity.badRequest().build();
    }

    return new ResponseEntity<>(
        seasonalRateService.createSeasonalRate(rate),
        HttpStatus.CREATED);
  }
}
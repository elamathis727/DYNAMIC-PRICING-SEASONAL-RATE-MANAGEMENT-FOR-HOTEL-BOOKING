package com.examly.springapp.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "seasonal_rate")
public class SeasonalRate {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long seasonalRateId;

  @ManyToOne
  @JoinColumn(name = "room_category_id", nullable = false)
  private RoomCategory roomCategory;

  @Column(nullable = false, length = 50)
  private String seasonName;

  @Column(nullable = false)
  private LocalDate startDate;

  @Column(nullable = false)
  private LocalDate endDate;

  @Column(nullable = false)
  private Double seasonalRateAmount;

  public Long getSeasonalRateId() {
    return seasonalRateId;
  }

  public void setSeasonalRateId(Long seasonalRateId) {
    this.seasonalRateId = seasonalRateId;
  }

  public RoomCategory getRoomCategory() {
    return roomCategory;
  }

  public void setRoomCategory(RoomCategory roomCategory) {
    this.roomCategory = roomCategory;
  }

  public String getSeasonName() {
    return seasonName;
  }

  public void setSeasonName(String seasonName) {
    this.seasonName = seasonName;
  }

  public LocalDate getStartDate() {
    return startDate;
  }

  public void setStartDate(LocalDate startDate) {
    this.startDate = startDate;
  }

  public LocalDate getEndDate() {
    return endDate;
  }

  public void setEndDate(LocalDate endDate) {
    this.endDate = endDate;
  }

  public Double getSeasonalRateAmount() {
    return seasonalRateAmount;
  }

  public void setSeasonalRateAmount(Double seasonalRateAmount) {
    this.seasonalRateAmount = seasonalRateAmount;
  }
}

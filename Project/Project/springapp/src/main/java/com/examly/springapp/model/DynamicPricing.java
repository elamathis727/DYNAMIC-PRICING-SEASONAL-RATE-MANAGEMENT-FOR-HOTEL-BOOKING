package com.examly.springapp.model;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "dynamic_pricing")
public class DynamicPricing {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long dynamicPricingId;

  @ManyToOne
  @JoinColumn(name = "room_category_id", nullable = false)
  private RoomCategory roomCategory;

  @Column(nullable = false)
  private Double priceAdjustment; 

  @Column(nullable = false)
  private LocalDate startDate;

  @Column(nullable = false)
  private LocalDate endDate;

  @Column(length = 100)
  private String reason;

  public Long getDynamicPricingId() {
    return dynamicPricingId;
  }

  public void setDynamicPricingId(Long dynamicPricingId) {
    this.dynamicPricingId = dynamicPricingId;
  }

  public RoomCategory getRoomCategory() {
    return roomCategory;
  }

  public void setRoomCategory(RoomCategory roomCategory) {
    this.roomCategory = roomCategory;
  }

  public Double getPriceAdjustment() {
    return priceAdjustment;
  }

  public void setPriceAdjustment(Double priceAdjustment) {
    this.priceAdjustment = priceAdjustment;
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

  public String getReason() {
    return reason;
  }

  public void setReason(String reason) {
    this.reason = reason;
  }
}


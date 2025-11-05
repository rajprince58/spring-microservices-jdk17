package com.example.order.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "orders")
public class Order {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String product;
  private Integer quantity;
  private Instant createdAt = Instant.now();

  public Order() {}

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getProduct() { return product; }
  public void setProduct(String product) { this.product = product; }

  public Integer getQuantity() { return quantity; }
  public void setQuantity(Integer quantity) { this.quantity = quantity; }

  public Instant getCreatedAt() { return createdAt; }
  public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}

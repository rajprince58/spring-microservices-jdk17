package com.example.order.controller;

import com.example.order.model.Order;
import com.example.order.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

  private final OrderRepository repo;

  public OrderController(OrderRepository repo) {
    this.repo = repo;
  }

  @GetMapping
  public List<Order> list() { return repo.findAll(); }

  @PostMapping
  public Order create(@RequestBody Order order) { return repo.save(order); }
}

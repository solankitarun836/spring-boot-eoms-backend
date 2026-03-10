package com.example.rjany.repository;

import org.springframework.data.repository.CrudRepository;

import com.example.rjany.model.Order;

public interface OrderRepository extends CrudRepository<Order, Long> {

}

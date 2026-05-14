package com.faisal.Trends.repository;

import com.faisal.Trends.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface productRepo extends JpaRepository<Product, Integer> {
}

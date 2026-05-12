package com.hafsa.ecommerce_api.repository;

import com.hafsa.ecommerce_api.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
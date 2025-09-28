// src/main/java/com/example/demo/repository/ProductRepository.java
package com.arvind.spring_CRUD.repo;

import com.arvind.spring_CRUD.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

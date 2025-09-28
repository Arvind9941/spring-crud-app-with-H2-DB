// src/main/java/com/arvind/spring_CRUD/service/ProductService.java
package com.arvind.spring_CRUD.service;

import com.arvind.spring_CRUD.dto.ProductDTO;
import java.util.List;

public interface ProductService {
    List<ProductDTO> getAllProducts();
    ProductDTO getProductById(Long id);
    ProductDTO createProduct(ProductDTO productDTO);
    ProductDTO updateProduct(Long id, ProductDTO productDTO);
    void deleteProduct(Long id);
}

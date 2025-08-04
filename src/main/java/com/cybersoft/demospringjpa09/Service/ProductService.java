package com.cybersoft.demospringjpa09.Service;

import com.cybersoft.demospringjpa09.DTO.ProductDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface ProductService {
    Page<ProductDTO> getAllProducts(Pageable pageable);
    Optional<ProductDTO> getProductById(int id);
    ProductDTO addProduct(ProductDTO productDTO);
    ProductDTO updateProduct(int id, ProductDTO productDTO);
    void deleteProduct(int id);
    Page<ProductDTO> searchProducts(String keyword, Pageable pageable);
}

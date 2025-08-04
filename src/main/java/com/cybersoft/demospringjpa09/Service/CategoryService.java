package com.cybersoft.demospringjpa09.Service;

import com.cybersoft.demospringjpa09.DTO.CategoryDTO;
import com.cybersoft.demospringjpa09.DTO.ProductDTO;

import java.util.List;
import java.util.Optional;

public interface CategoryService {
    List<CategoryDTO> getAllCategories();
    Optional<CategoryDTO> getCategoryById(Long id);
    CategoryDTO addCategory(CategoryDTO categoryDTO);
    CategoryDTO updateCategory(Long id, CategoryDTO categoryDTO);
    void deleteCategory(Long id);
    List<ProductDTO> getProductsByCategoryId(Long categoryId);
}

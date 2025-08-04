package com.cybersoft.demospringjpa09.Mapper;

import com.cybersoft.demospringjpa09.DTO.CategoryDTO;
import com.cybersoft.demospringjpa09.DTO.ProductDTO;
import com.cybersoft.demospringjpa09.entity.Category;
import com.cybersoft.demospringjpa09.entity.Product;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class CategoryMapper {
    public CategoryDTO toDTO(Category category) {
        return new CategoryDTO(
                category.getId(),
                category.getName(),
                category.getProducts().stream()
                        .map(product -> new ProductDTO(
                                product.getId(),
                                product.getName(),
                                product.getPrice(),
                                category.getId()))
                        .collect(Collectors.toList())
        );
    }

    public Category toEntity(CategoryDTO categoryDTO) {
        Category category = new Category();
        category.setId(categoryDTO.getId());
        category.setName(categoryDTO.getName());
        return category;
    }
}

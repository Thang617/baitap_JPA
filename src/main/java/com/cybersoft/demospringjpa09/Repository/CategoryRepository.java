package com.cybersoft.demospringjpa09.Repository;

import com.cybersoft.demospringjpa09.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}

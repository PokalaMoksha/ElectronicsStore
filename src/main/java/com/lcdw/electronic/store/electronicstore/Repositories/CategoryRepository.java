package com.lcdw.electronic.store.electronicstore.Repositories;

import com.lcdw.electronic.store.electronicstore.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,String> {
}

package com.lcdw.electronic.store.electronicstore.services;

import com.lcdw.electronic.store.electronicstore.controllers.PageableResponse;
import com.lcdw.electronic.store.electronicstore.dtos.CategoryDto;
import org.springframework.http.ResponseEntity;

public interface CategoryService {
    //create
    public ResponseEntity<CategoryDto>createCategory(CategoryDto categoryDto);


    //update
    public ResponseEntity<CategoryDto>updateCategory(CategoryDto categoryDto,String categoryId);


    //delete
    public void deleteCategory(String categoryId);


    //get all
    public PageableResponse<CategoryDto>getAllCategories(int pageNumber,int pageSize,String sortBy,String sortDir);


    //get single
    public ResponseEntity<CategoryDto>getSingleCategory(String categoryId);
}

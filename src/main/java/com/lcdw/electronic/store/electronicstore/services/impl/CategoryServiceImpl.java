package com.lcdw.electronic.store.electronicstore.services.impl;

import com.lcdw.electronic.store.electronicstore.Repositories.CategoryRepository;
import com.lcdw.electronic.store.electronicstore.controllers.PageableResponse;
import com.lcdw.electronic.store.electronicstore.dtos.CategoryDto;
import com.lcdw.electronic.store.electronicstore.entities.Category;
import com.lcdw.electronic.store.electronicstore.exceptions.ResourceNotFoundException;
import com.lcdw.electronic.store.electronicstore.helper.Helper;
import com.lcdw.electronic.store.electronicstore.services.CategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.lcdw.electronic.store.electronicstore.entities.Category;

import java.util.UUID;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private ModelMapper mapper;
    @Override
    public ResponseEntity<CategoryDto> createCategory(CategoryDto categoryDto) {
        String categoryId= UUID.randomUUID().toString();
        categoryDto.setCategoryId(categoryId);
        Category category=mapper.map(categoryDto,Category.class);
        Category savedCategory=categoryRepository.save(category);
        CategoryDto newDto=mapper.map(savedCategory,CategoryDto.class);
        return new ResponseEntity<>(newDto, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<CategoryDto> updateCategory(CategoryDto categoryDto, String categoryId) {
        Category category=categoryRepository.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Resource not found"));
        category.setTitle(categoryDto.getTitle());
        category.setDesc(categoryDto.getDesc());
        category.setCoverImage(categoryDto.getCoverImage());
        categoryRepository.save(category);
        CategoryDto updatedDto=mapper.map(category,CategoryDto.class);
        return new ResponseEntity<>(updatedDto,HttpStatus.OK);

    }

    @Override
    public void deleteCategory(String categoryId) {
        Category category=categoryRepository.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Resource not found"));
        categoryRepository.delete(category);

    }

    @Override
    public PageableResponse<CategoryDto> getAllCategories(int pageNumber,int pageSize,String sortBy,String sortDir) {
        Sort sort=(sortDir.equalsIgnoreCase("desc"))?(Sort.by(sortBy).descending()):(Sort.by(sortBy).ascending());
        Pageable pageable= PageRequest.of(pageNumber,pageSize,sort);
        Page<Category> page=categoryRepository.findAll(pageable);
        PageableResponse<CategoryDto>response= Helper.getPageableResponse(page,CategoryDto.class);
        return response;


    }

    @Override
    public ResponseEntity<CategoryDto> getSingleCategory(String categoryId) {
        Category category=categoryRepository.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Resource not found"));
        CategoryDto categoryDto=mapper.map(category,CategoryDto.class);
        return new ResponseEntity<>(categoryDto,HttpStatus.OK);
    }

}

package com.lcdw.electronic.store.electronicstore.controllers;

import com.lcdw.electronic.store.electronicstore.dtos.CategoryDto;
import com.lcdw.electronic.store.electronicstore.dtos.ProductDto;
import com.lcdw.electronic.store.electronicstore.entities.Category;
import com.lcdw.electronic.store.electronicstore.services.CategoryService;
import com.lcdw.electronic.store.electronicstore.services.ProductService;
import com.lcdw.electronic.store.electronicstore.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.lcdw.electronic.store.electronicstore.dtos.CategoryDto;
@RestController
@RequestMapping("/categories")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;
    @Autowired
    private ProductService productService;
    //create
    @PostMapping
    public ResponseEntity<CategoryDto>createCategory(@Valid @RequestBody CategoryDto categoryDto)
    {
        return categoryService.createCategory(categoryDto);
    }
    //update
    @PutMapping("/{categoryId}")
    public ResponseEntity<CategoryDto>updateCategory(@RequestBody CategoryDto categoryDto,@PathVariable String categoryId)
    {
        return categoryService.updateCategory(categoryDto,categoryId);
    }
    //delete
    @DeleteMapping("/{categoryId}")
    public ResponseEntity<ApiResponseMessage>deleteCategory(@PathVariable String categoryId) {
        categoryService.deleteCategory(categoryId);
        ApiResponseMessage responseMessage = ApiResponseMessage.builder().message("Category deleted Successfully").status(HttpStatus.OK).success(true).build();
        return new ResponseEntity<>(responseMessage, HttpStatus.OK);
    }
    //getall
    @GetMapping
    public PageableResponse<CategoryDto>getAllCategory(@RequestParam(value="pageNumber",defaultValue = "0",required = false) int pageNumber,
                                                       @RequestParam(value = "pageSize",defaultValue = "10",required = false) int pageSize,
                                                       @RequestParam(value="sortBy",defaultValue = "title",required = false) String sortBy,
                                                        @RequestParam(value = "sortDir",defaultValue = "title",required = false) String sortDir)
    {
        return categoryService.getAllCategories(pageNumber,pageSize,sortBy,sortDir);
    }


    //get single
    @GetMapping("/{categoryId}")
    public ResponseEntity<CategoryDto>getSingleCategory(@PathVariable String categoryId)
    {
        return categoryService.getSingleCategory(categoryId);
    }

    //create product with category
    @PostMapping("/{categoryId}/products")
    public ResponseEntity<ProductDto>createProductWithCategory(@RequestBody ProductDto productDto,@PathVariable("categoryId") String categoryId)
    {
        ProductDto productWithCategory=productService.createProductWithCategory(productDto,categoryId);
        return new ResponseEntity<>(productWithCategory,HttpStatus.CREATED);
    }

    @PutMapping("/{categoryId}/products/{productId}")
    public ResponseEntity<ProductDto>updateProductWithCategory(@PathVariable String categoryId,@PathVariable String productId)
    {
        ProductDto updatedProduct=productService.updateProductWithCategory(productId,categoryId);
        return new ResponseEntity<>(updatedProduct,HttpStatus.OK);
    }
    @GetMapping("/{categoryId}/products")
    public PageableResponse<ProductDto>getAllProductsWithinCategory(@PathVariable String categoryId,
                                                                    @RequestParam(value = "pageNumber",defaultValue = "0",required = false) int pageNumber,
                                                                    @RequestParam(value = "pageSize",defaultValue = "10",required = false) int pageSize,
                                                                    @RequestParam(value = "sortBy",defaultValue = "title",required = false) String sortBy,
                                                                    @RequestParam(value = "sortDir",defaultValue = "asc",required = false) String sortDir)
    {

        return productService.getAllProductsWithinCategory(categoryId,pageNumber,pageSize,sortBy,sortDir);
    }

}

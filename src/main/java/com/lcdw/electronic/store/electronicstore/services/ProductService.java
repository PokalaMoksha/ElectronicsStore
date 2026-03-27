

package com.lcdw.electronic.store.electronicstore.services;

import com.lcdw.electronic.store.electronicstore.controllers.PageableResponse;
import com.lcdw.electronic.store.electronicstore.dtos.ProductDto;
import com.lcdw.electronic.store.electronicstore.entities.Category;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

public interface ProductService {

    //create
    ProductDto createProduct(ProductDto productDto);

    //update
    ProductDto updateProduct(ProductDto productDto,String productId);

    //delete
    void deleteProduct(String productId);

    //get single
    ProductDto getSingleProduct(String productId);

    //get all products
    PageableResponse<ProductDto> getAllProducts(int pageNumber,int pageSize,String sortBy,String sortDir);

    //search
    PageableResponse<ProductDto> getByTitle(String subtitle,int pageNumber,int pageSize,String sortBy,String sortDir);

    //get all live products
    PageableResponse<ProductDto> getAllLive(int pageNumber,int pageSize,String sortBy,String sortDir);

    //
    ProductDto createProductWithCategory(ProductDto productDto,String categoryId);

    ProductDto updateProductWithCategory(String productId,String categoryId);

    PageableResponse<ProductDto>getAllProductsWithinCategory(String categoryId, int pageNumber, int pageSize, String sortBy, String sortDir);


}

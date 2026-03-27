package com.lcdw.electronic.store.electronicstore.controllers;

import com.lcdw.electronic.store.electronicstore.dtos.ProductDto;
import com.lcdw.electronic.store.electronicstore.dtos.UserDTO;
import com.lcdw.electronic.store.electronicstore.services.FileService;
import com.lcdw.electronic.store.electronicstore.services.ProductService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;
    @Autowired
    private FileService fileService;
    @Value("${product.image.path}")
    private String imageUploadPath;
    //create
    @PreAuthorize("hasAnyRole('ADMIN','SELLER')")
    @PostMapping
    public ResponseEntity<ProductDto> create(@RequestBody @Valid ProductDto productDto)
    {
        ProductDto response= productService.createProduct(productDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);

    }

    //update
    @PreAuthorize("hasAnyRole('ADMIN','SELLER')")
    @PutMapping("/{productId}")
    public ResponseEntity<ProductDto>update(@PathVariable String productId,@RequestBody @Valid ProductDto productDto)
    {
        ProductDto response=productService.updateProduct(productDto,productId);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }


    //delete
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{productId}")
    public ResponseEntity<ApiResponseMessage>delete(@PathVariable String productId)
    {
        productService.deleteProduct(productId);
        ApiResponseMessage responseMessage=ApiResponseMessage.builder().message("Product deleted Successfully").success(true).status(HttpStatus.OK).build();
        return new ResponseEntity<>(responseMessage,HttpStatus.OK);
    }

    //get single
    @PreAuthorize("permitAll()")
    @GetMapping("/{productId}")
    public ResponseEntity<ProductDto>getSingle(@PathVariable String productId)
    {
        ProductDto response=productService.getSingleProduct(productId);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }


    //get all
    @GetMapping
    public ResponseEntity<PageableResponse<ProductDto>> getAll(
            @RequestParam(value = "pageNumber", defaultValue = "0", required = false) int pageNumber,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "title", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir
    ) {

        PageableResponse<ProductDto> response =
                productService.getAllProducts(pageNumber, pageSize, sortBy, sortDir);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    //get all live
    @GetMapping("/live")
    public ResponseEntity<PageableResponse<ProductDto>>getAllLive(
            @RequestParam(value = "pageNumber", defaultValue = "0", required = false) int pageNumber,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "title", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir
    ) {
        PageableResponse<ProductDto>response=productService.getAllLive(pageNumber,pageSize,sortBy,sortDir);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }



    //search
    @GetMapping("/search/{query}")
    public ResponseEntity<PageableResponse<ProductDto>>getByTitle(@PathVariable String query,
            @RequestParam(value = "pageNumber", defaultValue = "0", required = false) int pageNumber,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "title", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir
    ) {
        PageableResponse<ProductDto>response=productService.getByTitle(query,pageNumber,pageSize,sortBy,sortDir);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    //upload file
    @PostMapping("/image/{userId}")
    public ResponseEntity<ImageResponseMessage>uploadFile(@RequestParam("userImage") MultipartFile file, @PathVariable String productId)throws IOException
    {
        String imageName=fileService.uploadFile(file,imageUploadPath);
        ProductDto product=productService.getSingleProduct(productId);
        product.setProductImageName(imageName);
        ProductDto productDto =productService.updateProduct(product,productId);
        ImageResponseMessage response=ImageResponseMessage.builder().ImageName(imageName).message("File uploaded").success(true).status(HttpStatus.CREATED).build();
        return new ResponseEntity<>(response,HttpStatus.CREATED);

    }
    //serve user
    @GetMapping("/image/{productId}")
    public void  serveImage(@PathVariable String productId, HttpServletResponse response) throws IOException
    {
        ProductDto productDto=productService.getSingleProduct(productId);
        InputStream resource=fileService.getResource(imageUploadPath,productDto.getProductImageName());
        response.setContentType(MediaType.IMAGE_JPEG_VALUE);
        StreamUtils.copy(resource,response.getOutputStream());

    }




}

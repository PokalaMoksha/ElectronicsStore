package com.lcdw.electronic.store.electronicstore.dtos;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto {


        private String productId;

        @NotBlank
        private String title;

        @NotBlank
        private String description;

        @NotNull
        @Min(1)
        private Integer price;

        @NotNull
        @Min(0)
        private Integer discountedPrice;

        @NotNull
        @Min(0)
        private Integer quantity;

        private boolean live;
        private boolean stock;

        private Date addedDate;

        private String productImageName;
        private CategoryDto category;

    }

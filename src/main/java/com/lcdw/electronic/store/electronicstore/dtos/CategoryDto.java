package com.lcdw.electronic.store.electronicstore.dtos;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDto {

    private String categoryId;
    @NotBlank(message = "Title cannot be empty!!!")
    private String title;
    @NotBlank(message="Description needs to be minimum of 3 charecters!!!")
    private String desc;
    private String coverImage;
}

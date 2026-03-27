package com.lcdw.electronic.store.electronicstore.dtos;

import com.lcdw.electronic.store.electronicstore.validate.ImageNameValid;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDTO {

    private String userId;
    @Size(min=3,max=15,message="Invalid User!!!")
    private String name;
    //@Email(message = "Invalid User Email")
    @Pattern(regexp ="^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$",message = "Invalid Email")
    private String email;
    @NotBlank(message="Password Required")
    private String password;
    @Size(min=3,max=7,message="Invalid Gender")
    private String gender;
    @NotBlank(message="Write About Yourself")
    private String about;

    private String image_name;
}

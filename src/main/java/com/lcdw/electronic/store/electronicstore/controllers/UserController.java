package com.lcdw.electronic.store.electronicstore.controllers;
import com.lcdw.electronic.store.electronicstore.dtos.UserDTO;
import com.lcdw.electronic.store.electronicstore.services.FileService;
import com.lcdw.electronic.store.electronicstore.services.UserService;
import jakarta.servlet.http.HttpServlet;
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
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private FileService fileService;
    @Value("${user.profile.image.path}")
    String imageUploadPath;

    //create
    @PostMapping
    public ResponseEntity<UserDTO> createUser(@Valid @RequestBody UserDTO userDto) {
        UserDTO userDto1 = userService.createUser(userDto);
        return new ResponseEntity<>(userDto1, HttpStatus.CREATED);
    }

    //update
    @PreAuthorize("hasAnyRole('BUYER','ADMIN')")
    @PutMapping("/{userId}")
    public ResponseEntity<UserDTO> updateUser(
            @PathVariable("userId") String userId,
            @Valid @RequestBody UserDTO userDto
    ) {
        UserDTO updatedUserDto = userService.updateUser(userDto, userId);
        return new ResponseEntity<>(updatedUserDto, HttpStatus.OK);
    }
    //delete
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponseMessage> deleteUser(@PathVariable String userId) {
        userService.deleteUser(userId);
        ApiResponseMessage message
                = ApiResponseMessage
                .builder()
                .message("User is deleted Successfully !!")
                .success(true)
                .status(HttpStatus.OK)
                .build();

        return new ResponseEntity<>(message, HttpStatus.OK);
    }
    //get single
    @PreAuthorize("hasAnyRole('BUYER','ADMIN')")
    @GetMapping("/{userId}")
    public ResponseEntity<UserDTO> getUser(@PathVariable String userId) {
        return new ResponseEntity<>(userService.getUserById(userId), HttpStatus.OK);
    }

    //get by email
    @PreAuthorize("hasAnyRole('BUYER','ADMIN')")
    @GetMapping("/email/{email}")
    public ResponseEntity<UserDTO> getUserByEmail(@PathVariable String email) {
        return new ResponseEntity<>(userService.getUserByEmail(email), HttpStatus.OK);
    }

    //search user
    @GetMapping("/search/{keywords}")
    public ResponseEntity<List<UserDTO>> searchUser(@PathVariable String keywords) {
        return new ResponseEntity<>(userService.searchUser(keywords), HttpStatus.OK);
    }
    //get all users
    @PreAuthorize("hasAnyRole('ADMIN','SELLER')")
    @GetMapping
    public ResponseEntity<PageableResponse<UserDTO>> getAllUsers(@RequestParam(value = "pageNumber",defaultValue ="0",required = false) int pageNumber, @RequestParam(value = "pageSize",defaultValue = "10",required = false) int pageSize,@RequestParam(value = "sortBy",defaultValue = "name",required = false) String sortBy,@RequestParam(value = "sortDir",defaultValue = "asc",required = false)String sortDir)
    {
        return new ResponseEntity<>(userService.getAllUsers(pageNumber,pageSize,sortBy,sortDir),HttpStatus.OK);
    }

    //user upload
@PostMapping("/image/{userId}")
    public ResponseEntity<ImageResponseMessage>uploadFile(@RequestParam("userImage")MultipartFile file,@PathVariable String userId)throws IOException
{
    String imageName=fileService.uploadFile(file,imageUploadPath);
    UserDTO user=userService.getUserById(userId);
    user.setImage_name(imageName);
    UserDTO userDto=userService.updateUser(user,userId);
    ImageResponseMessage response=ImageResponseMessage.builder().ImageName(imageName).message("File uploaded").success(true).status(HttpStatus.CREATED).build();
    return new ResponseEntity<>(response,HttpStatus.CREATED);

}

//serve user
    @GetMapping("/image/{userId}")
    public void  serveImage(@PathVariable String userId, HttpServletResponse response) throws IOException
    {
        UserDTO user=userService.getUserById(userId);
        InputStream resource=fileService.getResource(imageUploadPath,user.getImage_name());
        response.setContentType(MediaType.IMAGE_JPEG_VALUE);
        StreamUtils.copy(resource,response.getOutputStream());

    }



}


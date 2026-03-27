package com.lcdw.electronic.store.electronicstore.services;

import com.lcdw.electronic.store.electronicstore.controllers.PageableResponse;
import com.lcdw.electronic.store.electronicstore.dtos.UserDTO;

import java.util.List;

public interface UserService {
    // create user
    UserDTO createUser(UserDTO userDto);

    //update user
    UserDTO updateUser(UserDTO userDto,String userId);


    //get single userby id
    UserDTO getUserById(String userId);



    // get single user by email
    UserDTO getUserByEmail(String email);


    //delete user
    void deleteUser(String userId);


    //get all users
    PageableResponse<UserDTO> getAllUsers(int pageNumber, int pageSize, String sortBy, String sortDir);

    //search user
    List<UserDTO>searchUser(String keywords);






}

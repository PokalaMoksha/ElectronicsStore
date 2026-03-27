package com.lcdw.electronic.store.electronicstore.services.impl;

import com.lcdw.electronic.store.electronicstore.Repositories.RoleRepository;
import com.lcdw.electronic.store.electronicstore.Repositories.UserRepository;
import com.lcdw.electronic.store.electronicstore.controllers.PageableResponse;
import com.lcdw.electronic.store.electronicstore.dtos.UserDTO;
import com.lcdw.electronic.store.electronicstore.entities.Role;
import com.lcdw.electronic.store.electronicstore.entities.User;
import com.lcdw.electronic.store.electronicstore.exceptions.ResourceNotFoundException;
import com.lcdw.electronic.store.electronicstore.helper.Helper;
import com.lcdw.electronic.store.electronicstore.services.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class UserServiceImpl implements UserService
{
    @Autowired
    UserRepository userRepository;
    @Autowired
    RoleRepository roleRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;


    @Autowired
    private ModelMapper mapper;

    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);


    @Override
    public UserDTO createUser(UserDTO userDto) {

        logger.info("Creating user with email: {}", userDto.getEmail());

        String userId = UUID.randomUUID().toString();
        userDto.setUserId(userId);

        User user = dtoToEntity(userDto);
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));

        // 🔥 DEFAULT ROLE ASSIGNMENT
        Role role = roleRepository.findByName("ROLE_BUYER");
        user.getRoles().add(role);

        User savedUser = userRepository.save(user);

        logger.debug("User saved successfully with id: {}", savedUser.getUserId());

        return entityToDto(savedUser);
    }



    @Override
    public UserDTO updateUser(UserDTO userDto, String userId) {
      //  User user=userRepository.findById(userId).orElseThrow(()-> new RuntimeException("User with this id does not exist!!!"));
        User user=userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User with this id does not exist!!!"));
        user.setName(userDto.getName());
        user.setPassword(userDto.getPassword());
        user.setGender(userDto.getGender());
        user.setAbout(userDto.getAbout());
        user.setImage_name(userDto.getImage_name());
        User updatedUser=userRepository.save(user);
        UserDTO newDto=entityToDto(updatedUser);
        return newDto;
    }

    @Override
    public UserDTO getUserById( String userId) {
      //  User user=userRepository.findById(userId).orElseThrow(()-> new RuntimeException("User with this id does not exist!!!"));
        User user=userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("User with this id does not exist"));
        return entityToDto(user);
    }

    @Override
    public UserDTO getUserByEmail( String email) {
        User user=userRepository.findByEmail(email);
        return entityToDto(user);

    }
    @Override
    public List<UserDTO> searchUser(String keywords)
    {
        List<User>users=userRepository.findByNameContaining(keywords);
        List<UserDTO>userDtos=users.stream().map(user->entityToDto(user)).collect(Collectors.toList());
        return userDtos;
    }

    @Override
    public void deleteUser(String userId) {
        //User user=userRepository.findById(userId).orElseThrow(()->new RuntimeException("User with this id does not exist"));
        User user=userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User with this id does not exist!!!"));
        userRepository.delete(user);
    }

    @Override
    public PageableResponse<UserDTO> getAllUsers(int pageNumber, int pageSize, String sortBy, String sortDir) {
        Sort sort=(sortDir.equalsIgnoreCase("desc"))?(Sort.by(sortBy).descending()):(Sort.by(sortBy).ascending());
        Pageable pageable= PageRequest.of(pageNumber,pageSize,sort);
        Page<User> user1 =userRepository.findAll(pageable);
//        List<User>users=user1.getContent();
//        List<UserDTO>userdtos=users.stream().map(user->entityToDto(user)).collect(Collectors.toList());
//        PageableResponse<UserDTO> response=new PageableResponse<>();
//        response.setContent(userdtos);
//        response.setPageNumber(user1.getNumber());
//        response.setPageSize(user1.getSize());
//        response.setTotalElements(user1.getTotalPages());
//        response.setTotalPages(user1.getTotalPages());
//        response.setLastPage(user1.isLast());
        PageableResponse<UserDTO>response= Helper.getPageableResponse(user1,UserDTO.class);

        return response;

    }

    private UserDTO entityToDto(User savedUser) {
        //UserDTO userDto=UserDTO.builder()
          //      .userId(savedUser.getUserId())
            //    .name(savedUser.getName())
              //  .password(savedUser.getPassword())
                //.email(savedUser.getEmail())
                //.gender(savedUser.getGender())
                //.about(savedUser.getAbout())
                //.image_name(savedUser.getImage_name()).build();
        return mapper.map(savedUser,UserDTO.class);

    }

    private User dtoToEntity(UserDTO userDto) {
       // User user= User.builder()
         //       .userId(userDto.getUserId())
           //     .name(userDto.getName())
             //   .email(userDto.getEmail())
               // .password(userDto.getPassword())
                //.gender(userDto.getGender())
                //.about(userDto.getAbout())
                //.image_name(userDto.getImage_name()).build();



        return mapper.map(userDto,User.class);
    }


}

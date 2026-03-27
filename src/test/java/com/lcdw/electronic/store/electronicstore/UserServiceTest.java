package com.lcdw.electronic.store.electronicstore;

import com.lcdw.electronic.store.electronicstore.Repositories.UserRepository;
import com.lcdw.electronic.store.electronicstore.dtos.UserDTO;
import com.lcdw.electronic.store.electronicstore.entities.User;
import com.lcdw.electronic.store.electronicstore.services.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.mockito.internal.matchers.Null;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;


@SpringBootTest
public class UserServiceTest {
    @MockBean
    public UserRepository userRepository;
    @Autowired
    private UserService userService;
    @Autowired
    private ModelMapper mapper;
    User user;

    @BeforeEach
    public void init()
    {
        user=User.builder()
                .name("Moksha")
                .email("pokalamoksha@gmail.com")
                .password("1241")
                .gender("female")
                .image_name("abc.png")
                .about("This is for testing")
                .build();
    }
    UserDTO userDTO=UserDTO.builder()
            .name("Pokala Moksha")
            .gender("Female")
            .about("This is about updated user")
            .image_name("xyz.png")
            .build();

    @Test
    public void createUserTest()
    {
        Mockito.when(userRepository.save(Mockito.any())).thenReturn(user);
        UserDTO user1=userService.createUser(mapper.map(user, UserDTO.class));
        Assertions.assertNotNull(user1);
        System.out.println(user.getName());
        Assertions.assertEquals("Moksha",user.getName());
    }
    @Test
    public void updateUserTest()
    {
        String userId="abcde";

        Mockito.when(userRepository.findById(Mockito.anyString())).thenReturn(Optional.of(user));
        Mockito.when(userRepository.save(Mockito.any())).thenReturn(user);
        UserDTO updatedUser=userService.updateUser(userDTO,userId);
        Assertions.assertEquals(userDTO.getName(),updatedUser.getName());
        System.out.println("Updated username: "+ updatedUser.getName());
        Assertions.assertNotNull(updatedUser);

    }
    @Test
    public void deleteUserTest()
    {
        String userId="zyxvu";
        Mockito.when(userRepository.findById("zyxvu")).thenReturn(Optional.of(user));
        userService.deleteUser(userId);
        System.out.println("User deleted Successfully");
        Mockito.verify(userRepository,Mockito.times((1))).delete(user);
    }
    @Test
    public void getUserByIdTest()
    {
        String userId="abc123";
        Mockito.when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        UserDTO user1=userService.getUserById(userId);
        Assertions.assertEquals(user.getName(),user1.getName());
    }
    @Test
    public void getUserByEmailTest()
    {
        String email="pokalamoksha@gmail.com";
        Mockito.when(userRepository.findByEmail(email)).thenReturn(user);
        UserDTO user1=userService.getUserByEmail(email);
        Assertions.assertEquals(user.getEmail(),user1.getEmail());

    }
    @Test
    public void searchUserTest()
    {
        User user1=User.builder()
                        .name("Moksha Pokala")
                        .email("pokalamoksha@gmail.com")
                                .gender("Female")
                                        .about("This is Moksha")
                                                .password("1241")
                                                        .image_name("abc.png")
                                                                .build();
        User user2=User.builder()
                .name("Prasanna Pokala")
                .email("pokalaprasanna@gmail.com")
                .gender("Female")
                .about("This is Prasanna")
                .password("1243")
                .image_name("pqr.png")
                .build();
        User user3=User.builder()
                .name("Praveen Pokala")
                .email("pokalapraveen@gmail.com")
                .gender("Male")
                .about("This is Praveen")
                .password("1242")
                .image_name("xyz.png")
                .build();
        List<User>arr=new ArrayList<>();
        arr.add(user1);
        arr.add(user2);
        arr.add(user3);

        String keywords="Pokala";
        Mockito.when(userRepository.findByNameContaining(keywords)).thenReturn(arr);
        List<UserDTO> users= userService.searchUser(keywords);
        Assertions.assertEquals(3,users.size());
    }
//    @Test
//    public void getAllUsersTest()
//    {
//        Sort sort=Sort.by("name").ascending();
//
//
//        Mockito.when(userRepository.findAll((Pageable)Mockito.any())).thenReturn(page);
//    }






}

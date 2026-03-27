package com.lcdw.electronic.store.electronicstore;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lcdw.electronic.store.electronicstore.controllers.UserController;
import com.lcdw.electronic.store.electronicstore.dtos.UserDTO;
import com.lcdw.electronic.store.electronicstore.entities.User;
import com.lcdw.electronic.store.electronicstore.services.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class UserControllerTest {
    @MockBean
    private UserService userService;
    @Autowired
    private UserController userController;
    @Autowired
            private ModelMapper mapper;
    @Autowired
            private MockMvc mockMvc;
    User user;
    @BeforeEach
    public void init()
    {
        user= User.builder()
                .name("Moksha")
                .email("pokalamoksha@gmail.com")
                .password("1241")
                .gender("Female")
                .about("Hi this is moksha")
                .image_name("abc.png")
                .build();

    }
    @Test
    public void createUserTest() throws Exception{
        UserDTO dto = mapper.map(user, UserDTO.class);

        Mockito.when(userService.createUser(Mockito.any())).thenReturn(dto);
        //actual request for url
        mockMvc.perform(
                        MockMvcRequestBuilders.post("/users")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(convertObjectToJsonString(user))
                                .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").exists());


    }
        public String convertObjectToJsonString(Object user) throws Exception {
            try {
                return new ObjectMapper().writeValueAsString(user);
            } catch (Exception e) {
                e.printStackTrace();
                return null;

            }
        }








}

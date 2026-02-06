package com.example.rest_demo.integration;

import com.example.rest_demo.UserRepository;
import com.example.rest_demo.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static java.util.stream.IntStream.range;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class UserIntegrationTest {

    public static final String API_USERS_V1_URL = "/api/v1/users";
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
    }

    @Test
    @WithMockUser(roles = {"USER"})
    void sayHello() throws Exception {
        mockMvc.perform(get(API_USERS_V1_URL + "/hello"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello, User!"));
    }

    @Test
    @WithMockUser(roles = {"ADMIN"})
    void shouldPostNewUser() throws Exception {
        User jane = new User(null, "Jane", "jane@example.com");
        mockMvc.perform(post(API_USERS_V1_URL)
                .contentType(APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(jane)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Jane"));
    }

    @Test
    @WithMockUser(roles = {"USER"})
    void shouldGetUserById() throws Exception {
        User john = new User(null, "John", "john@example.com");
        User savedUser = userRepository.save(john);
        mockMvc.perform(get(API_USERS_V1_URL + "/" + savedUser.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John"));
    }

    @Test
    @WithMockUser(roles = {"USER"})
    void shouldThrowExceptionIfUserNotFound() throws Exception {
        mockMvc.perform(get(API_USERS_V1_URL + "/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(roles = {"ADMIN"})
    void shouldReturnErrorWhenNoUserNameProvided() throws Exception {
        User noNameUser = new User();
        noNameUser.setEmail("jane@example.com");
        mockMvc.perform(post(API_USERS_V1_URL)
                .contentType(APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(noNameUser)))
                .andExpect(status().isInternalServerError());
    }

    @Test
    @WithMockUser(roles = {"ADMIN"})
    void shouldUpdateUser() throws Exception {
        User john = new User(null, "John", "john@example.com");
        User savedUser = userRepository.save(john);
        savedUser.setName("Jane");
        mockMvc.perform(put(API_USERS_V1_URL)
                .contentType(APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(savedUser)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Jane"));
    }

    @Test
    @WithMockUser(roles = {"ADMIN"})
    void shouldDeleteUser() throws Exception {
        User john = new User(null, "John", "john@example.com");
        User savedUser = userRepository.save(john);
        mockMvc.perform(delete(API_USERS_V1_URL + "/" + savedUser.getId()))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(roles = {"USER"})
    void shouldReturnAllUsers() throws Exception {
        createUsersInRepository(20);
        mockMvc.perform(get(API_USERS_V1_URL + "/all")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content.length()").value(10));
    }

    private void createUsersInRepository(int amount) {
        range(1, amount+1).forEach(i -> {
            User user = new User();
            user.setName("User" + i);
            user.setEmail("user" + i + "@example.com");
            userRepository.save(user);
        });
    }

    @Test
    @WithMockUser(roles = {"USER"})
    void shouldReturn400WhenPageSizeIsTooLarge() throws Exception {
        mockMvc.perform(get(API_USERS_V1_URL + "/all")
                        .param("page", "0")
                        .param("size", "500")) // Over the @Max(100) limit
                .andExpect(status().isBadRequest());
    }
}

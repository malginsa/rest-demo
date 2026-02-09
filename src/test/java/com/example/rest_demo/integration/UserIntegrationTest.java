package com.example.rest_demo.integration;

import com.example.rest_demo.entity.UserCommand;
import com.example.rest_demo.repo.UserCommandRepository;
import com.example.rest_demo.repo.UserQueryRepository;
import com.example.rest_demo.entity.UserQuery;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.stream.LongStream;

import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class UserIntegrationTest {

    public static final String API_USERS_V1_URL = "/api/v1/users";
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserCommandRepository userCommandRepository;

    @Autowired
    private UserQueryRepository userQueryRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        userCommandRepository.deleteAll();
        userQueryRepository.deleteAll();
    }

    @Test
    @WithMockUser(roles = {"ADMIN"})
    void shouldPostNewUser() throws Exception {
        UserCommand jane = new UserCommand(null, "Jane", "jane@example.com");
        mockMvc.perform(post(API_USERS_V1_URL)
                .contentType(APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(jane)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Jane"));
    }

    @Test
    @WithMockUser(roles = {"USER"})
    void shouldGetUserById() throws Exception {
        UserQuery john = new UserQuery(1L, "John", "john@example.com");
        UserQuery savedUser = userQueryRepository.save(john);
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
        UserCommand noNameUserCommand = new UserCommand();
        noNameUserCommand.setEmail("jane@example.com");
        mockMvc.perform(post(API_USERS_V1_URL)
                .contentType(APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(noNameUserCommand)))
                .andExpect(status().isInternalServerError());
    }

    @Test
    @WithMockUser(roles = {"ADMIN"})
    void shouldUpdateUser() throws Exception {
        UserCommand john = new UserCommand(null, "John", "john@example.com");
        UserCommand savedUserCommand = userCommandRepository.save(john);
        savedUserCommand.setName("Jane");
        mockMvc.perform(put(API_USERS_V1_URL)
                .contentType(APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(savedUserCommand)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Jane"));
    }

    @Test
    @WithMockUser(roles = {"ADMIN"})
    void shouldDeleteUser() throws Exception {
        UserCommand john = new UserCommand(null, "John", "john@example.com");
        UserCommand savedUserCommand = userCommandRepository.save(john);
        mockMvc.perform(delete(API_USERS_V1_URL + "/" + savedUserCommand.getId()))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(roles = {"USER"})
    void shouldReturnAllUsers() throws Exception {
        createUsersInRepository(20);
        mockMvc.perform(get(API_USERS_V1_URL)
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content.length()").value(10));
    }

    private void createUsersInRepository(int amount) {
        LongStream.range(1, amount+1).forEach(i -> {
            UserQuery userQuery = new UserQuery(i, "User" + i, "user" + i + "@example.com");
            userQueryRepository.save(userQuery);
        });
    }

    @Test
    @WithMockUser(roles = {"USER"})
    void shouldReturn400WhenPageSizeIsTooLarge() throws Exception {
        mockMvc.perform(get(API_USERS_V1_URL)
                        .param("page", "0")
                        .param("size", "500")) // Over the @Max(100) limit
                .andExpect(status().isBadRequest());
    }
}

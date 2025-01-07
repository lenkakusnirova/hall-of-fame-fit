package cz.cvut.fit.tjv.hall_of_fame;

import cz.cvut.fit.tjv.hall_of_fame.domain.User;
import cz.cvut.fit.tjv.hall_of_fame.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.util.List;
import java.util.Set;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class UserControllerIntegrationTest {
    @Autowired
    MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @Test
    public void testUserGet() throws Exception {
        when(userService.findAll()).thenReturn(
                List.of(
                        new User(0L, "user0", List.of(), Set.of()),
                        new User(1L, "user1", List.of(), Set.of())
                )
        );
        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].id").value(0))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].username").value("user0"))
                .andExpect(MockMvcResultMatchers.jsonPath("$[1].id").value(1))
                .andExpect(MockMvcResultMatchers.jsonPath("$[1].username").value("user1"));
    }

    @Test
    public void testUserGetBadRequest() throws Exception {
        mockMvc.perform(get("/users/not-found"))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void testUserGetById() throws Exception {
        when(userService.findById(0L)).thenReturn(
                new User(0L, "user0", List.of(), Set.of())
        );
        mockMvc.perform(get("/users/0"))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(0))
                .andExpect(MockMvcResultMatchers.jsonPath("$.username").value("user0"));
    }
}

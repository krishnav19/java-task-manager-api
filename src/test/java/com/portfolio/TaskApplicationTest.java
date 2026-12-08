package com.portfolio;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest
@AutoConfigureMockMvc
class TaskApplicationTest {
 @Autowired MockMvc mvc;
 @Test void createTask() throws Exception {
 mvc.perform(post("/tasks").contentType("application/json").content("{\"title\":\"Study\",\"completed\":false}")).andExpect(status().isCreated()).andExpect(jsonPath("$.title").value("Study"));
 }
 @Test void invalidTask() throws Exception {
 mvc.perform(post("/tasks").contentType("application/json").content("{\"title\":\"\"}")).andExpect(status().isBadRequest());
 }
 @Test void missingTask() throws Exception {
 mvc.perform(get("/tasks/999999")).andExpect(status().isNotFound());
 }
}

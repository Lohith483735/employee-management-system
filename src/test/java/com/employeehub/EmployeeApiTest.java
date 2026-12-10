package com.employeehub;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest(properties={"spring.datasource.url=jdbc:h2:mem:testdb","spring.jpa.hibernate.ddl-auto=create-drop","employeehub.user=test","employeehub.password=test-password-only"})
@AutoConfigureMockMvc
class EmployeeApiTest {
 @Autowired MockMvc mvc;
 @Autowired EmployeeRepository repo;
 @Test void anonymousRedirected() throws Exception {mvc.perform(get("/api/employees")).andExpect(status().is3xxRedirection());}
 @Test @WithMockUser void requiresCsrf() throws Exception {mvc.perform(post("/api/employees")).andExpect(status().isForbidden());}
 @Test @WithMockUser void validation() throws Exception {mvc.perform(post("/api/employees").with(csrf()).contentType("application/json").content("{}")).andExpect(status().isBadRequest());}
 @Test @WithMockUser void crud() throws Exception {
 String json="{\"name\":\"Demo User\",\"email\":\"demo@example.com\",\"department\":\"Engineering\",\"title\":\"Developer\"}";
 mvc.perform(post("/api/employees").with(csrf()).contentType("application/json").content(json)).andExpect(status().isCreated());
 Long id=repo.findAll().stream().filter(e->e.email.equals("demo@example.com")).findFirst().orElseThrow().id;
 mvc.perform(get("/api/employees")).andExpect(status().isOk());
 mvc.perform(put("/api/employees/"+id).with(csrf()).contentType("application/json").content(json.replace("Developer","Engineer"))).andExpect(status().isOk()).andExpect(jsonPath("$.title").value("Engineer"));
 mvc.perform(delete("/api/employees/"+id).with(csrf())).andExpect(status().isNoContent());
 }
}
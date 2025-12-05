package ibs.training.spring.security.ssdemo2;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

//@org.springframework.security.test.context.support.WithMockUser(authorities = "ADMIN")
@AutoConfigureMockMvc
@SpringBootTest
@RequiredArgsConstructor(onConstructor_ = @Autowired)
class AboutTest {

  MockMvc mockMvc;

  @Test
  @SneakyThrows
  @DisplayName("about endpoint works correctly")
  void aboutEndpointWorksCorrectlyTest() {
    mockMvc.perform(get("/about"))
           .andExpect(status().isOk())
           .andExpect(content().string("Lorem ipsum dolor sit amet"));
  }

  @Test
  @SneakyThrows
  void greetingReturnsHelloAndUsername() {
    mockMvc.perform(get("/greeting")
                        .with(user("Vasya")))
           .andExpect(status().isOk())
           .andExpect(content().string("Hello, Vasya!"));
  }

  @Test
  void greetingWhenUnauthenticatedUserReturns401() throws Exception {
    mockMvc.perform(get("/greeting"))
           .andExpect(status().isUnauthorized());
  }
}

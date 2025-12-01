package ibs.training.spring.security.ssdemo2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@SpringBootApplication
public class SsDemo2Application {

  public static void main(String[] args) {
    SpringApplication.run(SsDemo2Application.class, args);
  }

  @Bean
  SecurityFilterChain securityFilterChain(HttpSecurity http) {
    return http.httpBasic(Customizer.withDefaults())
               .authorizeHttpRequests(authorizeRequests -> authorizeRequests
                                          .requestMatchers("/about").permitAll()
                                          .anyRequest().authenticated()
                                     ).build();
  }
}

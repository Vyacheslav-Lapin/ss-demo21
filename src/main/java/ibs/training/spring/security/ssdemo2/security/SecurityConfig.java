package ibs.training.spring.security.ssdemo2.security;

import lombok.AllArgsConstructor;
import lombok.val;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.*;

@Configuration
@EnableWebSecurity
@AllArgsConstructor
public class SecurityConfig {

  private final UserDetailsServiceImpl userDetailsService;

  @Bean
  public WebSecurityCustomizer webSecurityCustomizer() {
    return webSecurity -> webSecurity.ignoring().requestMatchers("/h2-console/**");
  }

  @Bean
  @SuppressWarnings("java:S1192")
  public SecurityFilterChain securityFilterChain(HttpSecurity http) {
    return http
//        .csrf(AbstractHttpConfigurer::disable)
        .sessionManagement(withDefaults())
/*.sessionManagement(sm ->
         sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))*/
        .authorizeHttpRequests(authorize ->
                                   authorize
                                       .requestMatchers("/login", "/deny.html", "/logout").permitAll()
                                       .requestMatchers("/company/**", "/user/**").authenticated()
                                       .requestMatchers("/info").permitAll()
                                       .requestMatchers("/**").denyAll()
                              )
//        .formLogin(withDefaults())
        .formLogin(fl -> fl
                       .loginPage("/login")
                       .loginProcessingUrl("/login")
                       .defaultSuccessUrl("/company", true) //страница после успешной аутентификации
                  )
        .build();
  }

  @Bean
  public AuthenticationProvider authenticationProvider() {
    val authenticationProvider = new DaoAuthenticationProvider(userDetailsService);
    authenticationProvider.setPasswordEncoder(new BCryptPasswordEncoder());
    return authenticationProvider;
  }
}

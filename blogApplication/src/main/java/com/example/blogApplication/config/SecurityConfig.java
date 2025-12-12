package com.example.blogApplication.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import com.example.blogApplication.service.CustomUserDetailsService;


@Configuration
public class SecurityConfig {


private final CustomUserDetailsService userDetailsService;


public SecurityConfig(CustomUserDetailsService userDetailsService) {
this.userDetailsService = userDetailsService;
}


@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
http
.authorizeHttpRequests(auth -> auth
.requestMatchers("/register", "/login", "/css/**", "/js/**", "/h2-console/**").permitAll()
.anyRequest().authenticated()
)
.formLogin(form -> form
.loginPage("/login")
.defaultSuccessUrl("/", true)
.permitAll()
)
.logout(logout -> logout
    .logoutUrl("/logout")              // logout link
    .logoutSuccessUrl("/login?logout") // logout ke baad login page
    .invalidateHttpSession(true)       // session clear
    .deleteCookies("JSESSIONID")       // cookie delete
    .permitAll()
)


.userDetailsService(userDetailsService);


// allow H2 console
http.csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**"));
http.headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()));


return http.build();
}


@Bean
public PasswordEncoder passwordEncoder() {
return new BCryptPasswordEncoder();
}


@Bean
public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
return authConfig.getAuthenticationManager();
}
}
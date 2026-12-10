package com.employeehub;
import org.springframework.context.annotation.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
@Configuration
public class SecurityConfig {
 @Bean SecurityFilterChain security(HttpSecurity http) throws Exception {
 return http.authorizeHttpRequests(a->a.anyRequest().authenticated()).formLogin(f->f.defaultSuccessUrl("/",true)).logout(l->l.logoutSuccessUrl("/login")).build();
 }
 @Bean UserDetailsService users(@Value("${employeehub.user}") String user,@Value("${employeehub.password}") String password){
 if(user.isBlank()||password.length()<12) throw new IllegalArgumentException("Set EMPLOYEEHUB_USER and a password of at least 12 characters");
 return new InMemoryUserDetailsManager(User.withUsername(user).password(new BCryptPasswordEncoder().encode(password)).roles("ADMIN").build());
 }
}
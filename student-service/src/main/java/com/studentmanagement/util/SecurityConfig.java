package com.studentmanagement.util;
//
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.WebSecurityConfigurer;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//@EnableWebSecurity
//public class SecurityConfig{
//
////    private SecurityFilterChain securityFilterChain(HttpSecurity http){
////        http.csrf(customizer -> customizer.disable())
////                        .
////
////        http.build();
////
////    }
//}
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//@Configuration
//public class SecurityConfig {
//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        http
//                .csrf(csrf -> csrf.disable()) // 🚫 disables CSRF checks
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/students/**").permitAll() // ✅ allows all /students APIs
//                        .anyRequest().permitAll()); // allows everything else too
//        return http.build();
//    }
//}
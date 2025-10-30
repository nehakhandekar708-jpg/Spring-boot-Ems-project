package com.ems.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	 @Bean
	 public PasswordEncoder passwordencoder() {
		 return new BCryptPasswordEncoder();
	 }
	 
	 @Bean
	    public SecurityFilterChain securityfilterChain(HttpSecurity http) throws Exception {
	        http
	        //.csrf(csrf -> csrf.disable())
	            .authorizeHttpRequests(auth -> auth
		             .requestMatchers("/home","/register/**","/custom-login","/login").permitAll()
		             .requestMatchers("/admin/**").hasRole("ADMIN")
	                .requestMatchers("/employee/**").hasRole("EMPLOYEE")
	                .requestMatchers("/manager/**").hasRole("MANAGER")


	                .anyRequest().authenticated()
	            )
	            .formLogin(form -> form
	                    .loginPage("/custom-login")
	                    .defaultSuccessUrl("/role-redirect", true)
	                    .permitAll()
	                )	           
	            .logout(logout -> logout.logoutSuccessUrl("/login?logout"))
	           // .csrf(csrf -> csrf.disable()); // Disable for non-browser clients
	            .csrf(csrf -> csrf
	                    .csrfTokenRepository(org.springframework.security.web.csrf.CookieCsrfTokenRepository.withHttpOnlyFalse())
	                );


	        return http.build();
	    }

}

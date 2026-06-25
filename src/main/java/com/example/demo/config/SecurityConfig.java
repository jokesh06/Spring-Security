package com.example.demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.demo.filter.JwtFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Autowired
	private UserDetailsService userDetailedService;
	@Autowired
	JwtFilter  jwtFilter;
	@Bean
	public SecurityFilterChain securityFilterChain (HttpSecurity http) throws Exception
	
	{
		
      http.csrf(cusomizer -> cusomizer.disable());
      http.authorizeHttpRequests(request -> request.requestMatchers("register","login").permitAll().anyRequest().authenticated());
     // http.formLogin(Customizer.withDefaults());//for ui form
      http.httpBasic(Customizer.withDefaults());
      http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
      http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
      
      
      return http.build();
	
	}
	
//	@Bean
//	public UserDetailsService userDetailedService()
//	{
//		UserDetails user=User
//				 .withDefaultPasswordEncoder()
//				 .username("jok")
//				 .password("we@124")
//			 .roles("USER")
//				 .build();
//		UserDetails user1=User
//				 .withDefaultPasswordEncoder()
//				 .username("Rak")
//				 .password("eee@124")
//			 .roles("ADMIN")
//				 .build();
//				 	
//		return new InMemoryUserDetailsManager();
//}

	@Bean
	public AuthenticationProvider authenticationProvider() {
	    DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
	    provider.setUserDetailsService(userDetailedService);
	    provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
	    return provider;
	}
	@Bean
	public AuthenticationManager authonticationManager(AuthenticationConfiguration config) throws Exception
	{
	   return  config.getAuthenticationManager();
	}
	

}

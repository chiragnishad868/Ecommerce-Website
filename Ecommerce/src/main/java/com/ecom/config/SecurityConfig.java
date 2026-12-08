package com.ecom.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

@Configuration
public class SecurityConfig {

	
	@Autowired
	private AuthenticationSuccessHandler authenticationSuccessHandler;
//	
//	@Autowired
//	@Lazy
//	private AuthFailureHandlerImpl authenticationFailureHandler;
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();//send b crypt password and email object to authentication provider
	}

	@Bean
	public UserDetailsService userDetailsService() {
		return new UserDetailsServiceImpl();//send email
	}

	
// to check username and password is coreect or not to the database	
	@Bean
	public DaoAuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider(userDetailsService());
//		authenticationProvider.setUserDetailsService(userDetailsService());
		authenticationProvider.setPasswordEncoder(passwordEncoder());
		return authenticationProvider;// if user and password successfully authenticated then return object as bean
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception
	{
		http.csrf(csrf->csrf.disable()).cors(cors->cors.disable())
				.authorizeHttpRequests(req->req.requestMatchers("/user/**").hasRole("USER")
				.requestMatchers("/admin/**").hasRole("ADMIN")
				.requestMatchers("/**").permitAll())
				
				.formLogin(form->form.loginPage("/signin")
						.loginProcessingUrl("/login")
				.successHandler(authenticationSuccessHandler))
				
						.logout(logout->logout.permitAll());
					
		
		return http.build();
	}
	
}
//.defaultSuccessUrl("/")
//.failureHandler(authenticationFailureHandler)
//.successHandler(authenticationSuccessHandler))
//.logout(logout->logout.permitAll());
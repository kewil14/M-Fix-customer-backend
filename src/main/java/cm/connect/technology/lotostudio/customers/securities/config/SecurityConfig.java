package cm.connect.technology.lotostudio.customers.securities.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import cm.connect.technology.lotostudio.customers.enums.RoleEnum;
import cm.connect.technology.lotostudio.customers.securities.jwt.JWTAutorizationFilter;
import cm.connect.technology.lotostudio.customers.service.impl.UserDetailsServiceImpl;

@Configuration
@EnableWebSecurity
public class SecurityConfig{
	
	@Autowired
	private UserDetailsServiceImpl userDetailsServiceImpl;
	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;
	
	private static final String[] AUTH_WHITELIST = {
	        "/swagger-resources/**",
	        "/swagger-ui.html",
	        "/swagger-ui/**",
	        "/v3/api-docs/**",
	        "/v2/api-docs/**",
	        "/webjars/**"
	};

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http
			.csrf().disable()
			.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS).and()
			.authorizeHttpRequests()
				.requestMatchers(AUTH_WHITELIST).permitAll()
				.requestMatchers("/authentification", "/api/images/**", "/reset-password/**", "/activate-account/**").permitAll()
				.requestMatchers(HttpMethod.GET, "/api/administrateur/**").hasAnyAuthority(RoleEnum.ROLE_ADMIN_CREATE, RoleEnum.ROLE_ADMIN_DELETE, RoleEnum.ROLE_ADMIN_READ, RoleEnum.ROLE_ADMIN_UPDATE, RoleEnum.ROLE_SUPER_USER)
				.requestMatchers(HttpMethod.PUT, "/api/administrateur/**").hasAnyAuthority(RoleEnum.ROLE_ADMIN_UPDATE, RoleEnum.ROLE_SUPER_USER)
				.requestMatchers(HttpMethod.POST, "/api/administrateur/**").hasAnyAuthority(RoleEnum.ROLE_ADMIN_CREATE, RoleEnum.ROLE_SUPER_USER)
				.requestMatchers(HttpMethod.DELETE, "/api/administrateur/**").hasAnyAuthority(RoleEnum.ROLE_ADMIN_DELETE, RoleEnum.ROLE_SUPER_USER)
				
				.anyRequest().authenticated().and()
			.addFilterBefore(new JWTAutorizationFilter(), UsernamePasswordAuthenticationFilter.class);
		
		return http.build();
	}
	
	@Bean
	AuthenticationManager authenticationManager(HttpSecurity http) 
	  throws Exception {
	    return http.getSharedObject(AuthenticationManagerBuilder.class)
	      .userDetailsService(userDetailsServiceImpl)
	      .passwordEncoder(bCryptPasswordEncoder)
	      .and()
	      .build();
	}
	
}

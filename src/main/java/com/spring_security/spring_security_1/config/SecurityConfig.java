package com.spring_security.spring_security_1.config;

import com.spring_security.spring_security_1.entity.Permission;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private final UserDetailsService userDetailsService;
    private final JwtAuthFilter jwtAuthFilter;

    public SecurityConfig(UserDetailsService userDetailsService, JwtAuthFilter jwtAuthFilter) {
        this.userDetailsService = userDetailsService;
        this.jwtAuthFilter = jwtAuthFilter;
    }

    @Bean
    public SecurityFilterChain filterCHain(HttpSecurity htpp) throws Exception {
        htpp
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(
                        auth -> auth
                                .requestMatchers("/api/v1/auth/login","/api/v1/usuario/create").permitAll()
                                .requestMatchers(HttpMethod.GET,"/api/v1/categoria/**").hasAuthority(Permission.CATEGORIA_READ.name())
                                .requestMatchers(HttpMethod.POST,"/api/v1/categoria/**").hasAuthority(Permission.CATEGORIA_CREATE.name())
                                .requestMatchers(HttpMethod.PUT,"/api/v1/categoria/**").hasAuthority(Permission.CATEGORIA_UPDATE.name())
                                .requestMatchers(HttpMethod.DELETE,"/api/v1/categoria/**").hasAuthority(Permission.CATEGORIA_DELETE.name())

                                .requestMatchers(HttpMethod.GET,"/api/v1/producto/**").hasAuthority(Permission.PRODUCTO_READ.name())
                                .requestMatchers(HttpMethod.POST,"/api/v1/producto/**").hasAuthority(Permission.PRODUCTO_CREATE.name())
                                .requestMatchers(HttpMethod.PUT,"/api/v1/producto/**").hasAuthority(Permission.PRODUCTO_UPDATE.name())
                                .requestMatchers(HttpMethod.DELETE,"/api/v1/producto/**").hasAuthority(Permission.PRODUCTO_DELETE.name())

                                .requestMatchers(HttpMethod.GET,"/api/v1/cliente/**").hasAuthority(Permission.CLIENTE_READ.name())
                                .requestMatchers(HttpMethod.POST,"/api/v1/cliente/**").hasAuthority(Permission.CLIENTE_CREATE.name())
                                .requestMatchers(HttpMethod.PUT,"/api/v1/cliente/**").hasAuthority(Permission.CLIENTE_UPDATE.name())
                                .requestMatchers(HttpMethod.DELETE,"/api/v1/cliente/**").hasAuthority(Permission.CLIENTE_DELETE.name())

                                .requestMatchers(HttpMethod.GET,"/api/v1/compra/**").hasAuthority(Permission.COMPRA_READ.name())
                                .requestMatchers(HttpMethod.POST,"/api/v1/compra/**").hasAuthority(Permission.COMPRA_CREATE.name())
                                .requestMatchers(HttpMethod.PUT,"/api/v1/compra/**").hasAuthority(Permission.COMPRA_UPDATE.name())
                                .requestMatchers(HttpMethod.DELETE,"/api/v1/compra/**").hasAuthority(Permission.COMPRA_DELETE.name())
                                .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
        return htpp.build();
    }
    @Bean
    public AuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(
                userDetailsService
        );
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
        return daoAuthenticationProvider;
    }
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}

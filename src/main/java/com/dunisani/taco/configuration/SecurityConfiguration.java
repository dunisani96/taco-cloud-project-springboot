package com.dunisani.taco.configuration;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration{

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize->authorize
                        .requestMatchers("/images/**","/css/**","/js/**").permitAll()
                        .requestMatchers("/").permitAll()
                        .requestMatchers("/orders/**").hasRole("USER")
                        .anyRequest()
                        .authenticated()
                )
                .formLogin(formLogin-> formLogin
                        .loginPage("/login")
                        .defaultSuccessUrl("/design",true)
                        .permitAll()
                )
                .logout(LogoutConfigurer::permitAll);
        http.csrf(csrf-> csrf.disable());
        http.headers(
                headers-> headers.frameOptions(frame->frame.disable()));
        return http.build();


    }

    @Bean
    public InMemoryUserDetailsManager userDetailsManager(PasswordEncoder passwordEncoder){
        UserDetails dunisani = User.builder()
                .username("dunisani")
                .password(passwordEncoder.encode("test123"))
                .roles("USER")
                .build();
        UserDetails fila = User.builder()
                .username("fila")
                .password(passwordEncoder.encode("test123"))
                .roles("USER","ADMIN")
                .build();
        UserDetails lucky = User.builder()
                .username("lucky")
                .password(passwordEncoder.encode("test123"))
                .roles("USER","ADMIN","MANAGER")
                .build();

        return new InMemoryUserDetailsManager(dunisani,lucky,fila);

    }
    @Bean
    public PasswordEncoder passwordEncoder(){
        return  new BCryptPasswordEncoder();
    }
}

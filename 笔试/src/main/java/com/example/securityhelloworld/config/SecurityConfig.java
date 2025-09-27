package com.example.securityhelloworld.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/login").permitAll() //允许所有用户（包括未认证的）访问/login路径。
                        .anyRequest().authenticated() //所有其他请求都必须经过认证
                )
                .httpBasic(withDefaults()) //启用HTTP基本认证，使用默认配置
                .formLogin(form -> form  //启用基于表单的登录。
                        .loginProcessingUrl("/login") //指定登录处理的URL路径为/login
                        .permitAll() //允许所有用户访问登录页面
                );

        return http.build(); //构建并返回配置好的SecurityFilterChain
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User.withUsername("test")
                .password("{noop}123456")
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(user);
    }
}

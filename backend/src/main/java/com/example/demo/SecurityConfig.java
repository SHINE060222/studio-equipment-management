package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

// 这是一个配置类，请启动时检查里面有没有需要创建并管理的对象。
@Configuration
public class SecurityConfig {
    // 告诉 Spring：“请调用这个方法，并把它返回的对象保存起来，供其他类注入使用。”
    // Spring 的默认规则是：@Bean 标在哪个方法上，就用方法名作为 Bean 名字。且 Bean 类型为 PasswordEncoder
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean 
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        return http
                .csrf(csrf -> csrf.disable())
                // 配置HTTP请求的访问规则
                .authorizeHttpRequests(auth -> auth
                    .requestMatchers(
                        "/auth/login",
                        "/swagger-ui/**",
                        "/swagger-ui.html",
                        "/v3/api-docs/**"
                    ).permitAll()
                    .anyRequest().authenticated()
                )
                    // 登录会话管理：不创建Session来保存用户的登录状态
                    .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                    )
                    // 关闭表单自动登录
                    .formLogin(form -> form.disable())
                    // 关闭basic登录即Authorization: Basic ... 因为该项目是Authorization:Bearer JWT
                    .httpBasic(basic -> basic.disable())
                    .build();
                
    }
}

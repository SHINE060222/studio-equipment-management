package com.example.demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.crypto.password.PasswordEncoder;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AppUserRepository users;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AppUserRepository users, 
                            JwtService jwtService,
                            PasswordEncoder passwordEncoder){
        this.users = users;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public String login(@Valid @RequestBody LoginRequest request){
        // username()方法是Java record 根据字段名自动生成的访问器。
        AppUser user = users.findByUsername(request.username())
                .orElseThrow(()->new RuntimeException("bad credentials"));

                // matches(原始密码, 数据库哈希)：判断二者是否对应
        if(!passwordEncoder.matches(request.password(),user.getPassword())){
            // 创建一个 RuntimeException 异常对象
            // 括号里的字符串传给构造器，成为这个异常对象的消息。
            throw new RuntimeException("bad credentials");
        }
        return jwtService.createToken(user.getUsername(),user.getRole());
    }
}

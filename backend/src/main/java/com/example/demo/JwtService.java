package com.example.demo;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService{
    private final SecretKey key;
    private final long expirationMs; 

    public JwtService(
            //构造器要一个字符串参数，值从配置项 app.jwt.secret 自动灌进来
            @Value("${app.jwt.secret}") String secret,
            @Value("${app.jwt.expiration-ms}") long expirationMs){
        // Keys是一个类（class）的名字,是jjwt 库写好的工具类，专门用来「制造密钥对象」
        // 把字符串变成字节数组
        // for(用) HMAC-SHA（一种用共享密钥算校验码的算法）造一把密钥
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expirationMs = expirationMs;
    }

    public String createToken(String username,String role){
        Date now = new Date();
        Date exp = new Date(now.getTime() + expirationMs);
        // Jwts是类名
        return Jwts.builder()
                .subject(username)
                .claim("role",role)
                .issuedAt(now)
                .expiration(exp)
                // 用 key 里的密钥，按约定算法（你这边是 HMAC）根据这些内容算出一串校验码。
                .signWith(key)
                .compact();

    }

    // 下面两个方法是业务常要的「我只要用户名 / 角色」，更方便读取
    public String getUsername(String token){
        return parse(token).getSubject();
    }

    public String getRole(String token){
        // get("role",String.class)： 从拆开后的票里，把名叫 "role" 的字段按字符串String类型取出来
        return parse(token).get("role",String.class);
    }

    // 这个方法是 验票 + 打开整袋内容（Claims）
    public Claims parse(String token){
        // 向 jjwt 要一个 读票用的建造器
        return Jwts.parser()
                // 只登记：以后验票请用这把 key（和造票 signWith(key) 用同一把）。此时还没看这张票，也还没对第三段。
                .verifyWith(key)
                // 按这些配置做出真正能用的解析器
                .build()
                // 解析这个带签名的、载荷是Claims的JWT，同时自动校验签名
                // 除了验签名，过期等也会在这里一起查
                .parseSignedClaims(token)
                // 拿到载荷部分
                .getPayload();
    }
}
package com.hendisantika.springbootcustomer.config;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Created by IntelliJ IDEA.
 * Project : springboot-customer
 * User: hendisantika
 * Email: hendisantika@gmail.com
 * Telegram : @hendisantika34
 * Link : s.id/hendisantika
 * Date: 11/12/26
 * Time: 05.31
 */
class JwtTokenUtilTests {

    private JwtTokenUtil jwtTokenUtil;

    @BeforeEach
    void setUp() {
        jwtTokenUtil = new JwtTokenUtil();
        ReflectionTestUtils.setField(jwtTokenUtil, "secret",
                "springboot-customer-test-jwt-secret-key-at-least-64-bytes-long-0123456789");
    }

    @Test
    void generateAndValidateToken() {
        UserDetails user = new User("hendisantika", "admin", List.of());

        String token = jwtTokenUtil.generateToken(user);

        assertThat(jwtTokenUtil.getUsernameFromToken(token)).isEqualTo("hendisantika");
        assertThat(jwtTokenUtil.validateToken(token, user)).isTrue();
        assertThat(jwtTokenUtil.validateToken(token, new User("pk", "pk", List.of()))).isFalse();
    }
}

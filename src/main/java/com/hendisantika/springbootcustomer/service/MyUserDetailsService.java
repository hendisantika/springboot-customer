package com.hendisantika.springbootcustomer.service;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.Locale;
import java.util.Map;

/**
 * Created by IntelliJ IDEA.
 * Project : springboot-customer
 * User: hendisantika
 * Email: hendisantika@gmail.com
 * Telegram : @hendisantika34
 * Date: 16/04/20
 * Time: 06.10
 */
@Service
@Transactional
public class MyUserDetailsService implements UserDetailsService {

    // demo users: username -> BCrypt hash, hashed once at startup (BCrypt is intentionally slow)
    private final Map<String, String> passwords;

    private final Map<String, String> roles = Map.of(
            "pk", "User",
            "hendisantika", "Admin");

    public MyUserDetailsService(PasswordEncoder passwordEncoder) {
        this.passwords = Map.of(
                "pk", passwordEncoder.encode("pk"),
                "hendisantika", passwordEncoder.encode("admin"));
    }

    // to fetch user details from the db..
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        String key = username == null ? "" : username.toLowerCase(Locale.ROOT);
        String password = passwords.get(key);
        if (password == null) {
            throw new UsernameNotFoundException("no user found");
        }
        return new User(key, password,
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + roles.get(key))));
    }

}

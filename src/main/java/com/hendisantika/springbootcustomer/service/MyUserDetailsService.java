package com.hendisantika.springbootcustomer.service;

import com.hendisantika.springbootcustomer.model.User;
import com.hendisantika.springbootcustomer.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.Collections;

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
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class MyUserDetailsService implements UserDetailsService {

    public static final String DEFAULT_ROLE = "User";

    private final UserRepository userRepository;

    // to fetch user details from the db..
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(() -> new UsernameNotFoundException("no user found"));

        String role = StringUtils.hasText(user.getRole()) ? user.getRole() : DEFAULT_ROLE;

        return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + role)));
    }

}

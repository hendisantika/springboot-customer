package com.hendisantika.springbootcustomer.config;

import com.hendisantika.springbootcustomer.model.User;
import com.hendisantika.springbootcustomer.repository.UserRepository;
import com.hendisantika.springbootcustomer.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Created by IntelliJ IDEA.
 * Project : springboot-customer
 * User: hendisantika
 * Email: hendisantika@gmail.com
 * Telegram : @hendisantika34
 * Link : s.id/hendisantika
 * Date: 11/12/26
 * Time: 05.58
 */
@SpringBootTest
class PasswordAuthenticationTests {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Test
    void correctPasswordAuthenticates() {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken("hendisantika", "admin"));

        assertThat(authentication.isAuthenticated()).isTrue();
    }

    @Test
    void wrongPasswordIsRejected() {
        assertThatThrownBy(() -> authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken("hendisantika", "wrong-password")))
                .isInstanceOf(BadCredentialsException.class);
    }

    @Test
    void registeredUserPasswordIsStoredAsBcryptHash() {
        User user = new User(null, "Hendi", "Santika", "newuser", "secret", "User");

        userService.create(user);

        String stored = userRepository.findById(user.getId()).orElseThrow().getPassword();
        assertThat(stored).isNotEqualTo("secret").startsWith("$2");
        assertThat(passwordEncoder.matches("secret", stored)).isTrue();
    }
}

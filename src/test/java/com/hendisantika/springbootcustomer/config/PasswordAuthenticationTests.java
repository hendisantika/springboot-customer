package com.hendisantika.springbootcustomer.config;

import com.hendisantika.springbootcustomer.model.User;
import com.hendisantika.springbootcustomer.repository.UserRepository;
import com.hendisantika.springbootcustomer.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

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
    void seededDemoUserAuthenticatesWithItsRole() {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken("HendiSantika", "admin"));

        assertThat(authentication.isAuthenticated()).isTrue();
        assertThat(authentication.getAuthorities()).extracting(GrantedAuthority::getAuthority)
                .contains("ROLE_Admin").doesNotContain("ROLE_User");
    }

    @Test
    void wrongPasswordIsRejected() {
        assertThatThrownBy(() -> authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken("hendisantika", "wrong-password")))
                .isInstanceOf(BadCredentialsException.class);
    }

    @Test
    void unknownUserIsRejected() {
        assertThatThrownBy(() -> authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken("nobody", "secret")))
                .isInstanceOf(BadCredentialsException.class);
    }

    @Test
    void registeredUserIsStoredHashedAndCanAuthenticate() {
        userService.create(new User(null, "Hendi", "Santika", "newuser", "secret", "Admin"));

        User stored = userRepository.findByUsernameIgnoreCase("newuser").orElseThrow();
        assertThat(stored.getPassword()).isNotEqualTo("secret").startsWith("$2");
        assertThat(passwordEncoder.matches("secret", stored.getPassword())).isTrue();
        // role from the request is ignored
        assertThat(stored.getRole()).isEqualTo("User");

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken("newuser", "secret"));
        assertThat(authentication.getAuthorities()).extracting(GrantedAuthority::getAuthority)
                .contains("ROLE_User").doesNotContain("ROLE_Admin");
    }

    @Test
    void duplicateUsernameIsRejected() {
        assertThatThrownBy(() -> userService.create(new User(null, "X", "Y", "PK", "secret", null)))
                .isInstanceOfSatisfying(ResponseStatusException.class,
                        e -> assertThat(e.getStatusCode()).isEqualTo(HttpStatus.CONFLICT));
    }

    @Test
    void blankPasswordIsRejected() {
        assertThatThrownBy(() -> userService.create(new User(null, "X", "Y", "blank", " ", null)))
                .isInstanceOfSatisfying(ResponseStatusException.class,
                        e -> assertThat(e.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST));
    }
}

package com.hendisantika.springbootcustomer.config;

import com.hendisantika.springbootcustomer.model.User;
import com.hendisantika.springbootcustomer.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created by IntelliJ IDEA.
 * Project : springboot-customer
 * User: hendisantika
 * Email: hendisantika@gmail.com
 * Telegram : @hendisantika34
 * Link : s.id/hendisantika
 * Date: 11/12/26
 * Time: 06.00
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DemoUserInitializer implements ApplicationRunner {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    // seeds the demo users that used to be hardcoded in MyUserDetailsService
    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        seed("hendisantika", "admin", "Hendi", "Santika", "Admin");
        seed("pk", "pk", "PK", "", "User");
    }

    private void seed(String username, String rawPassword, String firstname, String lastname, String role) {
        if (userRepository.existsByUsernameIgnoreCase(username)) {
            return;
        }
        userRepository.save(new User(null, firstname, lastname, username, passwordEncoder.encode(rawPassword), role));
        log.info("Seeded demo user '{}'", username);
    }
}
